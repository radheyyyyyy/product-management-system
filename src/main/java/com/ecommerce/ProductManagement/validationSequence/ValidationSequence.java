package com.ecommerce.ProductManagement.validationSequence;

import jakarta.validation.GroupSequence;

@GroupSequence({BasicValidation.class, AdvancesValidation.class})
public interface ValidationSequence {
}

