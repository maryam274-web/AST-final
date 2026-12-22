describe('Assertion types', () => {
  beforeEach(() => {
    cy.login('standard_user', 'secret_sauce')
  })

  it('checks that the cart icon is visible', () => {
    cy.get('.shopping_cart_link').should('be.visible')
  })

  it('checks the page title text', () => {
    cy.get('.title').should('have.text', 'Products')
  })

  it('checks the sort dropdown has the expected default value attribute', () => {
    cy.get('[data-test="product-sort-container"]')
      .find('option:selected')
      .should('have.attr', 'value', 'az')
  })

  it('asserts the error message does not exist after a successful login', () => {
    cy.get('[data-test="error"]').should('not.exist')
  })
})