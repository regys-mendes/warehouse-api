package com.regysmendes.warehouse_api.exceptions;

public record StandardError(Long timeStamp,
                            Integer status,
                            String error,
                            String message,
                            String path) {
}
