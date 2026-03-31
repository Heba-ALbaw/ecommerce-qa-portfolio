# Test Plan - E-Commerce Web Application

## 1. Objective
The objective of this test plan is to validate the critical functionality, usability, and reliability of the e-commerce application across the main user journeys. The plan covers manual testing and automation testing for the core workflows.

## 2. Scope
### In Scope
- Login
- Product listing
- Add to cart
- Remove from cart
- Cart validation
- Checkout information
- Checkout overview
- Order completion
- Logout
- Negative validation scenarios

### Out of Scope
- Payment gateway integrations outside the demo flow
- Real production database validation
- Security penetration testing
- Accessibility audit
- Mobile native app testing

## 3. Test Types
- Smoke Testing
- Functional Testing
- Regression Testing
- UI Testing
- Exploratory Testing
- Negative Testing
- Automation Regression Testing

## 4. Test Environment
- Application URL: `https://www.saucedemo.com/`
- Browser: Chrome
- Operating System: Windows / macOS / Linux
- Automation Stack: Selenium + Java + TestNG + Maven

## 5. Entry Criteria
- Application URL is accessible
- Test credentials are available
- Test environment is stable
- Automation dependencies are installed

## 6. Exit Criteria
- Critical and high-priority test cases executed
- Blocking defects documented
- Automation smoke suite completed
- Test summary prepared

## 7. Deliverables
- Test Plan
- Test Scenarios
- Test Cases
- Requirements Traceability Matrix
- Bug Reports
- Automation Framework
- Test Execution Results

## 8. Risks
- Demo environment downtime
- Browser or locator instability
- Limited control over external demo data
- Third-party site UI changes affecting automation

## 9. Mitigation
- Use stable locators where possible
- Keep base URL and credentials configurable
- Capture screenshots on failure
- Maintain concise smoke coverage for quick validation

## 10. Approval
Prepared for portfolio and interview demonstration purposes.
