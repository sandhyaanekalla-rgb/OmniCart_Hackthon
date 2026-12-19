import os
import pytest
from selenium import webdriver
from selenium.webdriver.chrome.service import Service

@pytest.fixture
def driver():
    path = os.getenv('CHROMEDRIVER', r'C:\WebDriver\chromedriver-win64\chromedriver-win64\chromedriver.exe')
    service = Service(path) if os.path.isfile(path) else Service()
    options = webdriver.ChromeOptions()
    options.add_argument('--start-maximized')
    browser = webdriver.Chrome(service=service, options=options)
    yield browser
    browser.quit()
