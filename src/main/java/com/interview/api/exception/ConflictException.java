package com.interview.api.exception;

/**
 * Throw this for the "interesting" business rule almost every problem
 * statement has: double-booking, overselling stock, re-assigning a closed
 * task, borrowing an unavailable book, etc. Always check-and-throw BEFORE
 * you mutate or save anything.
 *
 * Usage:
 *   if (book.getCopiesAvailable() <= 0) {
 *       throw new ConflictException("No copies available for this book");
 *   }
 */
public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
