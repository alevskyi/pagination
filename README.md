# Sample app to test pagination

### Description
App uses 2 entities: User and PhoneNumber. User can have multiple phone numbers.
App fetches Users along with related PhoneNumbers from the database. 
It prints 3 pages (by the size of 3) of users to stdout. 
Logs provided bellow demonstrate that each page fetches only necessary data, without using extra queries.

### Logs
https://gist.github.com/alevskyi/9e8e0ab813c2d7010dd10a5820bd4f72
