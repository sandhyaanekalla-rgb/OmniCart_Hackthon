const { defineConfig } = require('@playwright/test');
module.exports = defineConfig({ testDir:'./tests', timeout:30000, reporter:[['list'],['html',{outputFolder:'playwright-report',open:'never'}]], use:{ baseURL:'https://www.saucedemo.com', trace:'retain-on-failure', screenshot:'only-on-failure', video:'retain-on-failure' } });
