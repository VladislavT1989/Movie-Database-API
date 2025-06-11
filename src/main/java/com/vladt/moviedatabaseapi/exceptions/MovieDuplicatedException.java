package com.vladt.moviedatabaseapi.exceptions;

public class MovieDuplicatedException extends RuntimeException {
    //The duplicated movie's ID
    private final Long mid;

    public MovieDuplicatedException(String message) {
        super(message);
        this.mid = null;
    }
    public MovieDuplicatedException(Long mid) {
        super("Movie already exists with ID: " + mid);
        this.mid = mid;
    }

    public Long getMid() {
        return mid;
    }
}
