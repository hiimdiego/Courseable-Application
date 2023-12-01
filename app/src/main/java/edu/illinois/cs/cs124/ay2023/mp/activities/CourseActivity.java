package edu.illinois.cs.cs124.ay2023.mp.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.function.Consumer;
import edu.illinois.cs.cs124.ay2023.mp.R;
import edu.illinois.cs.cs124.ay2023.mp.application.CourseableApplication;
import edu.illinois.cs.cs124.ay2023.mp.helpers.ResultMightThrow;
import edu.illinois.cs.cs124.ay2023.mp.models.Course;
import edu.illinois.cs.cs124.ay2023.mp.models.Rating;
import edu.illinois.cs.cs124.ay2023.mp.models.Summary;
import edu.illinois.cs.cs124.ay2023.mp.network.Client;

public class CourseActivity extends AppCompatActivity {
  @SuppressLint("SetTextI18n")
  @Override
  protected void onCreate(@Nullable Bundle unused) {
    super.onCreate(unused);

    //Load this activity's layout and set the title
    setContentView(R.layout.activity_course);

    //Set up our UI
    TextView descriptionTextView = findViewById(R.id.description);
    //TextView titleTextView = findViewById(R.id.title);
    runOnUiThread(() -> {
      descriptionTextView.setText("");
    });
    RatingBar ratingBar = findViewById(R.id.rating);

    // Retrieve the intent that started this activity, get the summary, and deserialize
    // Once we have a summary, make the request using the client for course details (getCourse?)
    Intent intent = getIntent();
    Bundle bundle = intent.getExtras();
    String key = bundle.getString("summary");
    ObjectMapper mapper = new ObjectMapper();
    CourseableApplication application = (CourseableApplication) getApplication();
    Client client = application.getClient();
    Summary summary;
    try {
      summary = mapper.readValue(key, Summary.class);
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }

    Consumer<ResultMightThrow<Rating>> rCallback =
        (result) -> {
          try {
            runOnUiThread(
                () -> {
                  ratingBar.setRating(result.getValue().getRating());
                });
          } catch (Exception e) {
            throw new RuntimeException(e);
          }
        };
    ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
      public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
        ratingBar.setRating(rating);
        client.postRating(new Rating(summary, rating), rCallback);
      }
    });

    Consumer<ResultMightThrow<Course>> callback = courseResultMightThrow -> {
      Course course = courseResultMightThrow.getValue();
      runOnUiThread(() -> {
        descriptionTextView.setText(summary.toString() + " " + course.getDescription());
      });
    };

    application.getClient().getCourse(summary, callback);
    application.getClient().getRating(summary, rCallback);
  }
}
