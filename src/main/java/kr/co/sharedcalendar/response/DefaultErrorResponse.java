package kr.co.sharedcalendar.response;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class DefaultErrorResponse implements IErrorResponse {
    public String message;
}

