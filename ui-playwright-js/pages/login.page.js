class LoginPage { constructor(page){this.page=page;} async open(){await this.page.goto('/');} async login(user,pass){await this.page.locator('#user-name').fill(user);await this.page.locator('#password').fill(pass);await this.page.locator('#login-button').click();} }
module.exports={LoginPage};
