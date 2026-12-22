describe('Alias and custom command', () => {
  beforeEach(() => {
    cy.login('standard_user', 'secret_sauce')
  })

  it('uses an alias to reference an element twice in the same test', () => {
    cy.get('.inventory_item').first().as('firstItem')

    cy.get('@firstItem').find('.inventory_item_name').should('be.visible')
    cy.get('@firstItem').find('button').click()
    cy.get('@firstItem').find('button').should('have.text', 'Remove')
  })

  it('logs in using the custom login command instead of repeating steps', () => {
    cy.url().should('include', '/inventory.html')
  })
})