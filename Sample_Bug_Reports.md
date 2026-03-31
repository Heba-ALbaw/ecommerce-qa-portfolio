# Sample Bug Reports

> These are portfolio-style sample bug reports to demonstrate bug documentation skills. They can be adapted to any demo or real e-commerce application.

---

## Bug Report 1
**Bug ID:** BUG-001  
**Title:** Checkout form allows submission with missing mandatory data  
**Module:** Checkout  
**Severity:** High  
**Priority:** High  
**Precondition:** User is logged in and has at least one product in cart  

**Steps to Reproduce:**
1. Navigate to cart
2. Click Checkout
3. Leave one or more mandatory fields empty
4. Click Continue

**Expected Result:**  
System should block the action and display a clear validation message.

**Actual Result:**  
System proceeds or validation message is unclear / inconsistent.

**Status:** Open

---

## Bug Report 2
**Bug ID:** BUG-002  
**Title:** Cart badge does not update correctly after removing an item  
**Module:** Cart  
**Severity:** Medium  
**Priority:** Medium  

**Steps to Reproduce:**
1. Add product to cart
2. Verify cart badge shows count
3. Remove product
4. Observe cart badge

**Expected Result:**  
Cart badge should decrement or disappear if cart becomes empty.

**Actual Result:**  
Cart badge remains unchanged.

**Status:** Open

---

## Bug Report 3
**Bug ID:** BUG-003  
**Title:** Invalid login message is not user-friendly  
**Module:** Login  
**Severity:** Low  
**Priority:** Medium  

**Steps to Reproduce:**
1. Open login page
2. Enter invalid username/password
3. Click Login

**Expected Result:**  
A clear, user-friendly validation message is displayed.

**Actual Result:**  
Message is too technical or unclear for end users.

**Status:** Open
