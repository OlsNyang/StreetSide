# Project Development Guide for Agents

This document provides essential information for developers and AI agents working on the **StreetSide** project.

## 1. Build/Configuration Instructions

Currently, the project is in its early stages and consists mainly of documentation. However, the environment is equipped for Node.js development.

### Prerequisites
- **Node.js**: v20.20.0 or higher
- **npm**: v10.8.2 or higher

### Setup
Since there is no `package.json` yet, you can initialize the project by running:
```bash
npm init -y
```

If dependencies are added in the future, use:
```bash
npm install
```

## 2. Testing Information

### Running Tests
For basic Node.js scripts, you can run tests using the built-in `node` command or a test runner like `jest` or `mocha` if added later.

To run a simple test file:
```bash
node <test_file>.js
```

### Adding New Tests
1. Create a new file in the root directory or a `tests/` directory (e.g., `feature.test.js`).
2. Use the built-in `assert` module or a preferred testing framework.
3. Ensure the test exits with a non-zero code on failure to support CI/CD pipelines.

### Test Example
Below is a simple demonstration of a test using the Node.js `assert` module:

```javascript
const assert = require('assert');

function add(a, b) {
    return a + b;
}

try {
    assert.strictEqual(add(1, 2), 3);
    console.log('Test passed!');
} catch (err) {
    console.error('Test failed!');
    process.exit(1);
}
```

## 3. Additional Development Information

### Code Style
- Follow standard JavaScript/Node.js conventions.
- Use `const` and `let` instead of `var`.
- Use strict equality (`===`).
- Maintain consistent indentation (usually 2 or 4 spaces as per project evolution).

### Debugging
- Use `console.log` for quick debugging.
- Use the built-in Node.js debugger or IDE-specific debugging tools (e.g., IntelliJ/WebStorm) for more complex issues.
