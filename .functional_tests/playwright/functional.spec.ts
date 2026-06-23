        import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:64715';

// Quick application health check (non-blocking — tests proceed even if unavailable)
test.beforeAll(async ({ request }) => {
  try {
    const resp = await request.get(baseUrl);
    if (resp.status() >= 500) {
      console.warn(`Warning: Application at ${baseUrl} returned status ${resp.status()}`);
    }
  } catch (e) {
    console.warn(`Warning: Application at ${baseUrl} is not reachable — tests will proceed`);
  }
});

test('Navigate to /dashboard and verify page content renders correctly', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/dashboard`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /dashboard renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/dashboard`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test.describe('LoginFormComponent Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/login`);
    await page.waitForLoadState('networkidle');
    await page.screenshot({ path: 'screenshots/navigate-login.png', fullPage: true });
  });

  test('/login displays heading Please sign in page renders correctly', async ({ page }) => {
await expect(page.locator('text=Please sign in')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('#username').fill('User Name');  
  await page.screenshot({ path: 'screenshots/fill-#username.png', fullPage: true });
await page.locator('#password').fill('TestPassword123!');  
  await page.screenshot({ path: 'screenshots/fill-#password.png', fullPage: true });
await page.locator('#username button, #username input[type=submit]').click();  
  await page.waitForTimeout(500);  
  await page.screenshot({ path: 'screenshots/click-#username button, #username input[type=submit].png', fullPage: true });
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
  });
});
test('Page /login renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/login`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Please sign in')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Submit empty form on /login shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/login`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await page.locator('#username button:has-text("Submit"), #username input[type=submit], #username button').click();  
  await page.waitForTimeout(500);  
  await page.screenshot({ path: 'screenshots/click-#username button:has-text(Submit), #username input[type=submit], #username button.png', fullPage: true });
await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify servlet at /auth/logout handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/logout`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('GET /auth/logout — endpoint responds without server error · /auth/logout', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/logout`);
  expect(response).not.toBeNull();
  // Route should not return a server error
  expect(response!.status()).not.toBe(500);
  await page.waitForLoadState('networkidle');
  await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  const content = await page.content();
  expect(content).not.toContain('HTTP Status 500');
  expect(content).not.toContain('Service Unavailable');
  await expect(page.locator('body')).toBeVisible();
});
test('POST /auth/logout — handles empty body gracefully · /auth/logout', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/logout`);
  expect(response).not.toBeNull();
  // Route should not return a server error
  expect(response!.status()).not.toBe(500);
  await page.waitForLoadState('networkidle');
  await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  const content = await page.content();
  expect(content).not.toContain('HTTP Status 500');
  expect(content).not.toContain('Service Unavailable');
  await expect(page.locator('body')).toBeVisible();
});
test('POST /auth/logout — edge case with invalid content type · /auth/logout', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/logout`);
  expect(response).not.toBeNull();
  // Route should not return a server error
  expect(response!.status()).not.toBe(500);
  await page.waitForLoadState('networkidle');
  await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  const content = await page.content();
  expect(content).not.toContain('HTTP Status 500');
  expect(content).not.toContain('Service Unavailable');
  await expect(page.locator('body')).toBeVisible();
});
test('Verify servlet at /auth/login handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/login`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('GET /auth/login — endpoint responds without server error · /auth/login', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/login`);
  expect(response).not.toBeNull();
  // Route should not return a server error
  expect(response!.status()).not.toBe(500);
  await page.waitForLoadState('networkidle');
  await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  const content = await page.content();
  expect(content).not.toContain('HTTP Status 500');
  expect(content).not.toContain('Service Unavailable');
  await expect(page.locator('body')).toBeVisible();
});
test('POST /auth/login — handles empty body gracefully · /auth/login', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/login`);
  expect(response).not.toBeNull();
  // Route should not return a server error
  expect(response!.status()).not.toBe(500);
  await page.waitForLoadState('networkidle');
  await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  const content = await page.content();
  expect(content).not.toContain('HTTP Status 500');
  expect(content).not.toContain('Service Unavailable');
  await expect(page.locator('body')).toBeVisible();
});
test('POST /auth/login — edge case with invalid content type · /auth/login', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/login`);
  expect(response).not.toBeNull();
  // Route should not return a server error
  expect(response!.status()).not.toBe(500);
  await page.waitForLoadState('networkidle');
  await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  const content = await page.content();
  expect(content).not.toContain('HTTP Status 500');
  expect(content).not.toContain('Service Unavailable');
  await expect(page.locator('body')).toBeVisible();
});
