package edu.sst.peertutoringexchange.validation;
import jakarta.validation.ConstraintValidator; import jakarta.validation.ConstraintValidatorContext;
public class TrimmedLengthValidator implements ConstraintValidator<TrimmedLength,String> { private int min,max; public void initialize(TrimmedLength a){min=a.min();max=a.max();} public boolean isValid(String v,ConstraintValidatorContext c){if(v==null)return true; int n=v.trim().length(); return n>=min&&n<=max;} }
