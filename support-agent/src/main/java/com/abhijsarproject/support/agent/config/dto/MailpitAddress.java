package com.abhijsarproject.support.agent.config.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An email address as represented in Mailpit API responses.
 */
public record MailpitAddress(
        @JsonProperty("Name") String name,
        @JsonProperty("Address") String address
) {
}

/**
 *
 * @JsonProperty acts as a bridge (or translator) between a JSON field name and a Java variable name.
 * When Spring Boot or Jackson converts JSON text into a Java object (called deserialization), it matches names strictly by exact spelling and capitalization.
 *
 * Why it is needed here
 *
 * 1. What Mailpit sends (Capital letters):json
 * {
 *   "Name": "Alice",
 *   "Address": "alice@example.com"
 * }
 * Use code with caution.
 * 2. What Java expects by default (Lowercase letters):
 * In Java, variable names start with a lowercase letter (String name, String address). Without @JsonProperty, Jackson looks for "name" and "address" in the JSON. Because the JSON has "Name" and "Address", Jackson thinks the fields are missing and sets your Java variables to null.
 *
 * How @JsonProperty fixes it
 *
 * By adding @JsonProperty("Name") String name, you are telling Jackson:
 * "Look for "Name" (with a capital N) in the JSON, and put its value into my lowercase name variable in Java."
 */