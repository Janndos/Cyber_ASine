# 🔐 Cyber A-Sine Encryption Algorithm — Interactive Cryptography Platform

> A custom-designed encryption algorithm inspired by trigonometric transformations, developed as part of an **interactive educational platform for cryptography**.  
> Built using **Java (Spring Boot)** and **React**, the platform allows users to explore and compare classical, modern, and experimental encryption algorithms.

---

## 🧠 Overview

The **Cyber A-Sine Algorithm** is a **symmetric encryption scheme** leveraging nonlinear transformations derived from **sine and arcsine functions**.  
Its purpose is **educational**, designed to illustrate creative cipher design and to show how small mathematical changes can greatly affect security.

While not intended for production-level encryption, Cyber A-Sine demonstrates principles of nonlinearity, diffusion, and reversibility — key aspects of modern cryptography.

---

## 🧩 Core Concept

Unlike conventional ciphers (based on modular arithmetic or XOR operations), **Cyber A-Sine** maps plaintext characters into the domain of the **sine function**, applies multi-layer trigonometric transformations, and then reverses them during decryption using the **arcsine** inverse function.

### ✳️ Character Encoding
Each plaintext character `c` is normalized into a floating-point value in the range `[-1, 1]`:

```
x = (ord(c) - 128) / 128
```

This ensures compatibility with trigonometric domains and guarantees reversibility.

### 🔑 Key Generation
A **256-bit (32-byte)** secret key generates a **unique seed** for each character position `i`:

```
seed_i = Σ key[j] << (8 × (j mod 8)) ⊕ (7919 × i)
```

The seed is then expanded into a pseudo-random vector of five values `k0...k4`, each in `[-0.5, 0.5]`.

### 🔒 Encryption Formula

```
y = sin(sin(sin(sin(sin(x + k0) + k1) + k2) + k3) + k4)
```

This **five-layer nonlinear mapping** makes the ciphertext highly non-linear and visually unpredictable.

### 🔁 Permutation Layer
A deterministic shuffle based on the **key hash** permutes the ciphertext, diffusing statistical patterns.

### 🔓 Decryption
To decrypt, reverse the permutation and apply **arcsine** transformations in reverse order:

```
x = arcsin(arcsin(arcsin(arcsin(arcsin(y) − k4) − k3) − k2) − k1) − k0
```

The recovered `x` is then mapped back to the closest valid ASCII character.

---

## 🧮 Example Trace

```
'H' → float: −0.3125
Key: [−0.20, 0.41, −0.33, 0.17, 0.05]
Rounds: −0.5038 → −0.6902 → −0.7765 → −0.8014 → −0.7691
Encrypted: −0.7691

Decrypting −0.7691
Inverse Rounds: −0.8014 → −0.7765 → −0.6902 → −0.5038 → −0.3125
Recovered: 'H'
```

---

## 🧠 Architecture

```
bcs-project-2-2-group-9-eugen-dev-cipher/
│
├── backend/                   # Java Spring Boot backend (encryption API)
│   ├── controllers/            # REST endpoints for encryption/decryption
│   ├── services/               # Cyber A-Sine and other algorithm logic
│   ├── model/                  # Request/response data models
│   └── utils/                  # Key generation, PRNG, math utilities
│
├── frontend/                  # React-based front-end interface
│   ├── components/             # UI components for algorithm selection
│   ├── pages/                  # Interactive encryption demo
│   ├── assets/                 # Visual resources
│   └── App.jsx                 # Main React application
│
└── README.md                   # Project documentation
```

---

## 🧪 Comparative Evaluation

| Property | Cyber A‑Sine | RSA‑OAEP |
|-----------|--------------|-----------|
| Randomness (NIST STS) | ❌ Failed Monobit, Runs, Entropy | ✅ Passed |
| Avalanche Effect | 23% | 50% (ideal) |
| PRNG Predictability | Predictable (`java.util.Random`) | Secure |
| Plaintext Recovery | Fully broken (4 min) | Secure |

> **Conclusion:** Cyber A‑Sine is cryptographically weak, but serves as an excellent **educational cipher design experiment**.

---

## 📊 Experiment Summary

- **Platform:** Java Spring Boot (Backend) + React (Frontend)  
- **Compared Algorithms:** Caesar, Vigenère, Enigma, AES, RSA, Cyber A‑Sine  
- **Tests Conducted:** NIST STS, Avalanche Effect, PRNG analysis, Full plaintext recovery  
- **Result:** Cyber A‑Sine offers insight into nonlinear reversible design but fails modern cryptographic standards.

---

## 🧱 Educational Goals

This project serves as a **learning platform** for:
- Understanding classical and modern encryption algorithms  
- Exploring algorithmic weaknesses via interactive testing  
- Visualizing encryption transformations step by step  
- Designing and evaluating custom ciphers like Cyber A‑Sine

---

## 💻 Technologies Used

- **Java 17 (Spring Boot)** — Backend API and encryption logic  
- **React.js + CSS** — Frontend interface and visualization  
- **RESTful Architecture** — Communication between frontend and backend  
- **JSON** — Request/response format for encryption operations  

---

## 🧩 Future Work

- Replace `java.util.Random` with a secure PRNG (e.g., `SecureRandom`)  
- Add more trigonometric variants (cosine/tangent models)  
- Integrate support for additional algorithms (DES, ECC, Diffie‑Hellman)  
- Include a **cipher design sandbox** for user‑defined transformations  
- Gamify the platform with cryptography challenges  

---

## 👨‍💻 Authors

**Group 09 – BCS Project 2.2 (Maastricht University)**  
- Stefano Bertini Coppero  
- Marios Petrides  
- Sheena Gallagher  
- Ethan de Beer  
- **Eugeniu Gheorghiță**  
- Bogdan Sârbu  
- Dima Mykhalchyshen  

---

## 📚 References

- Knuth, D. (1997). *The Art of Computer Programming, Vol. 2*  
- Daemen, J., & Rijmen, V. (2002). *The Design of Rijndael: AES*  
- Bellare & Rogaway (1994). *Optimal Asymmetric Encryption*  
- NIST SP 800‑22. *A Statistical Test Suite for Random and Pseudorandom Number Generators*  

---

## 🗂️ License

This project is provided for **educational and research purposes only**.  
Not intended for real-world secure communication.

---

*Last updated: October 2025*
