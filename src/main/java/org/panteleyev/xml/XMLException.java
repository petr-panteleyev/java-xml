// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.xml;

/// Wrapper for all kinds of XML related exceptions.
public class XMLException extends RuntimeException {
    /// Creates a new XMLException instance with the cause.
    ///
    /// @param cause the cause
    public XMLException(Throwable cause) {
        super(cause);
    }
}
