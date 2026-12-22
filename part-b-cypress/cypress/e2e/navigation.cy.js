describe('Navigation', () => {
  beforeEach(() => {
    cy.visit('https://www.saucedemo.com')
    cy.get('[data-test="username"]').type('standard_user')
    cy.get('[data-test="password"]').type('secret_sauce')
    cy.get('[data-test="login-button"]').click()
  })

  it('opens the correct page when a menu link is clicked', () => {
    cy.get('#react-burger-menu-btn').click()
    cy.get('#about_sidebar_link').should('be.visible').click()
    cy.url().should('include', 'saucelabs.com')
  })

  it('visits two pages in sequence and checks titles/headings', () => {
    cy.get('.title').should('have.text', 'Products')

    cy.get('.shopping_cart_link').click()
    cy.url().should('include', '/cart.html')
    cy.get('.title').should('have.text', 'Your Cart')
  })
})