package edu.sst.peertutoringexchange.validation;
import jakarta.validation.Constraint; import jakarta.validation.Payload; import java.lang.annotation.*;
@Documented @Constraint(validatedBy=TrimmedLengthValidator.class) @Target({ElementType.FIELD,ElementType.PARAMETER,ElementType.TYPE_USE}) @Retention(RetentionPolicy.RUNTIME)
public @interface TrimmedLength { String message() default "Length is outside the allowed range"; int min(); int max(); Class<?>[] groups() default {}; Class<? extends Payload>[] payload() default {}; }
