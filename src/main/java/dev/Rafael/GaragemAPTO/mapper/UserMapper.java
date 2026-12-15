package dev.Rafael.GaragemAPTO.mapper;

import dev.Rafael.GaragemAPTO.controller.request.UserRequest;
import dev.Rafael.GaragemAPTO.controller.response.UserResponse;
import dev.Rafael.GaragemAPTO.entity.User;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserMapper {

	public static User toUser(UserRequest request){
		return User.builder()
				.username(request.username())
				.password(request.password())
				.build();
	}

	public static UserResponse toUserResponse(User user){
		return UserResponse.builder()
				.id(user.getId())
				.username(user.getUsername())
				.cargo(user.getCargo())
				.pessoaId(user.getPessoa() != null ? user.getPessoa().getId() : null)
				.build();
	}
}
