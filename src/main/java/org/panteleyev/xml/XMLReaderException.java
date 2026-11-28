// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.xml;

/// Wrapper for XML reader exceptions.
public class XMLReaderException extends XMLException {
    /// Creates a new XMLReaderException instance with the cause.
    ///
    /// @param cause the cause
    public XMLReaderException(Throwable cause) {
        super(cause);
    }
}
