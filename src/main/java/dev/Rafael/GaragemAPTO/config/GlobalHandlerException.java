package dev.Rafael.GaragemAPTO.config;

import dev.Rafael.GaragemAPTO.exceptions.CarNotYour;
import dev.Rafael.GaragemAPTO.exceptions.ConflictException;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.exceptions.UsernameOrPasswordInvalidException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {

	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handleResourceNotFoundException(ResourceNotFoundException ex) {
		return ex.getMessage();
	}

	@ExceptionHandler(ConflictException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public String handleConflictException(ConflictException ex) {
		return ex.getMessage();
	}

	@ExceptionHandler(UsernameOrPasswordInvalidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String handleUsernameOrPasswordInvalidException(UsernameOrPasswordInvalidException ex) {
		return ex.getMessage();
	}

	@ExceptionHandler(CarNotYour.class)
	@ResponseStatus(HttpStatus.FORBIDDEN)
	public String handleCarNotYour(CarNotYour ex) {
		return ex.getMessage();
	}

}
