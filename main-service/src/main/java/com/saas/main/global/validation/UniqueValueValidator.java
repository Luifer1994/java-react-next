package com.saas.main.global.validation;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class UniqueValueValidator implements ConstraintValidator<UniqueValue, Object> {

    @PersistenceContext
    private EntityManager entityManager;

    private Class<?> entityClass;
    private String field;

    @Override
    public void initialize(UniqueValue constraintAnnotation) {
        this.entityClass = constraintAnnotation.entityClass();
        this.field = constraintAnnotation.field();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // Use @NotNull or @NotBlank for null checks
        }

        String queryString = String.format("SELECT count(e) FROM %s e WHERE e.%s = :value", entityClass.getSimpleName(), field);
        Query query = entityManager.createQuery(queryString);
        query.setParameter("value", value);
        
        long count = (long) query.getSingleResult();
        return count == 0;
    }
}
