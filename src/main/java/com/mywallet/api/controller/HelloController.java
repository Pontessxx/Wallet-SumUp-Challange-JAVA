package com.mywallet.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.*;
import java.util.Map;

@RestController
@RequestMapping("/hello")
public class HelloController {
    /**
     * Health check API</br>
     * returns a message "Hello this is my api working" in the navigator
     * @return ResponseEntity with status message
     **/
    @Operation(
            summary = "Health check API",
            description = "Endpoint hello - checking the api"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "API working correctly",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\"message\": \"Hello this is my api working\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Intern Servidor Error",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\"status\": \"500\", \"error\": \"INTERNAL_SERVER_ERROR\", \"message\": \"Unexpected error\"}"
                            )
                    )
            )
    })
    @GetMapping
    public Map<String, String> hello() {
        return Map.of("message", "Hello this is my api working");
    }

}