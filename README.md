
# QRDecoder — QR Matrix Decoding Engine

A lightweight Java implementation of QR code matrix decoding, exploring binary data processing, matrix traversal, and information reconstruction without third-party libraries.

## Overview

QRDecoder demonstrates the fundamental principles of extracting encoded information from a QR code represented as a two-dimensional binary matrix.

The project focuses on algorithmic problem-solving and low-level data processing.

## Key Features

- Two-dimensional binary matrix processing
- Zigzag data extraction
- QR mask reversal
- Binary-to-text conversion
- Payload length extraction
- Dependency-free Java implementation

## Technology Stack

| Technology | Application |
|---|---|
| Java | Core algorithm implementation |
| Binary processing | Encoded data extraction |
| Matrix traversal | QR module navigation |
| Bit manipulation | Mask reversal |
| Data encoding | Message reconstruction |

## Algorithm Workflow

1. Receive a binary QR code matrix.
2. Traverse selected matrix columns in a zigzag pattern.
3. Reverse the predefined QR mask.
4. Extract the encoded bit sequence.
5. Read the payload length.
6. Convert eight-bit values into characters.
7. Return the decoded message.

## Getting Started

Requirements: Java Development Kit (JDK).

Compile the source file:

```bash
javac CodeWars.java
```

The implementation exposes the following method:

```java
public static String scanner(int[][] qrcode)
```

The method accepts a compatible binary QR matrix and returns the decoded text.

## Technical Scope

The current implementation is a focused educational decoder that assumes a 21 x 21 QR matrix, a predefined masking pattern, and a short byte-mode payload.

It does not currently support direct image scanning, arbitrary QR versions, dynamic mask detection, or Reed-Solomon error correction.

## Future Development

- QR code recognition from images
- Automatic mask detection
- Support for additional QR versions
- Reed-Solomon error correction
- Comprehensive input validation
- Automated unit testing
- Web-based decoding interface

## Skills Demonstrated

- Algorithm design
- Matrix manipulation
- Binary data processing
- Java programming
- Information encoding
- Computational problem-solving

## Author

**Anna Mykhailyk**

Academic project in infocommunication engineering and software development.

[GitHub Profile](https://github.com/aaaiigghht)
