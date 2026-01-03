package com.anand.JobProfile.DTO;

public class SignupDto {
    private UserDto userDto;
    private StudentDto studentDto;

    public SignupDto(){}

    public SignupDto(UserDto userDto, StudentDto studentDto) {
        this.userDto = userDto;
        this.studentDto = studentDto;
    }

    public UserDto getUserDto() {
        return userDto;
    }

    public void setUserDto(UserDto userDto) {
        this.userDto = userDto;
    }

    public StudentDto getStudentDto() {
        return studentDto;
    }

    public void setStudentDto(StudentDto studentDto) {
        this.studentDto = studentDto;
    }
}
