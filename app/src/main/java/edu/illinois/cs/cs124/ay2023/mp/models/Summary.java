package edu.illinois.cs.cs124.ay2023.mp.models;

import androidx.annotation.NonNull;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Model holding the course summary information shown in the summary list.
 *
 * @noinspection unused
 */
public class Summary implements Comparable<Summary> {
  private String subject;



  /**
   * Get the subject for this Summary.
   *
   * @return the subject for this Summary
   */
  @NotNull
  public final String getSubject() {
    return subject;
  }

  private String number;

  /**
   * Get the number for this Summary.
   *
   * @return the number for this Summary
   */
  @NotNull
  public final String getNumber() {
    return number;
  }

  private String label;

  /**
   * Get the label for this Summary.
   *
   * @return the label for this Summary
   */
  @NotNull
  public final String getLabel() {
    return label;
  }

  /** Create an empty Summary. */
  public Summary() {}

  /**
   * Create a Summary with the provided fields.
   *
   * @param setSubject the department for this Summary
   * @param setNumber the number for this Summary
   * @param setLabel the label for this Summary
   */
  public Summary(@NonNull String setSubject, @NonNull String setNumber, @NotNull String setLabel) {
    subject = setSubject;
    number = setNumber;
    label = setLabel;
  }

  /** {@inheritDoc} */
  @NonNull
  @Override
  public String toString() {
    return subject + " " + number + ": " + label;
  }

  @Override
  public int compareTo(Summary summary) {
    if (number.compareTo(summary.number) < 0) {
      return -1;
    } else if (number.compareTo(summary.number) > 0) {
      return 1;
    } else {
      if (subject.compareTo(summary.subject) < 0) {
        return -1;
      } else if (subject.compareTo(summary.subject) > 0) {
        return 1;
      } else {
        return 0;
      }
    }
  }

  public static List<Summary> filter(List<Summary> list, String filter) {
    List<Summary> filtered = new ArrayList<>();
    String trimmed = filter.trim();
    String lowered = trimmed.toLowerCase();
    for (Summary summary : list) {
      if (summary.toString().toLowerCase().contains(lowered)) {
        filtered.add(summary);
      }
    }

    Collections.sort(filtered);
    filtered.sort((first, second) -> {
      int firstIndex = first.toString().toLowerCase().indexOf(lowered);
      int secondIndex = second.toString().toLowerCase().indexOf(lowered);
      return Integer.compare(firstIndex, secondIndex);
    });


    return filtered;
  }
}
