package com.example.session10_data_binding.model.entity;

import com.example.session10_data_binding.validator.UniqueEmail;
import com.example.session10_data_binding.validator.UniquePhone;
import com.example.session10_data_binding.validator.UniqueUsername;
import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "customers")

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Username không được để trống")
   @UniqueUsername
    private String username;

    @NotBlank(message = "Password không được để trống")
    @Size(min = 6,message = "Password phải từ 6 ký tự trở lên ")
    private String password;

    @NotBlank(message = "Email không được để trống")
    @Email
    @UniqueEmail
    private String email;

   @UniquePhone
    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^(03|05|07|08|09)[0-9]{8}$",
            message = "Số điện thoại phải có 10 số và bắt đầu bằng 03, 05, 07, 08, hoặc 09")
    private String phone;


    private boolean status = true;
    @Enumerated(EnumType.STRING)
    private ROLE role;


}
