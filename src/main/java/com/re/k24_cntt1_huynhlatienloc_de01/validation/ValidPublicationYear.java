package com.re.k24_cntt1_huynhlatienloc_de01.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = PublicationYearValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPublicationYear {
    String message() default "Năm xuất bản không được lớn hơn năm hiện tại.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
