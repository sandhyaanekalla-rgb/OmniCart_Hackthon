import pytest
from selenium.webdriver.common.by import By

@pytest.mark.smoke
@pytest.mark.parametrize('username,password,expected_url', [
    ('standard_user','secret_sauce','inventory'),
])
def test_login_smoke(driver, username, password, expected_url):
    driver.get('https://www.saucedemo.com/')
    driver.find_element(By.ID,'user-name').send_keys(username)
    driver.find_element(By.ID,'password').send_keys(password)
    driver.find_element(By.ID,'login-button').click()
    assert expected_url in driver.current_url

@pytest.mark.smoke
def test_locked_out_user(driver):
    driver.get('https://www.saucedemo.com/')
    driver.find_element(By.ID,'user-name').send_keys('locked_out_user')
    driver.find_element(By.ID,'password').send_keys('secret_sauce')
    driver.find_element(By.ID,'login-button').click()
    assert 'locked out' in driver.find_element(By.CSS_SELECTOR,"[data-test='error']").text.lower()
