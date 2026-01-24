package model;

import exception.InvalidInputException;

public interface Schedulable {
    void reschedule(String newDateTime) throws InvalidInputException;
    void cancel();
    boolean isActive();
}
