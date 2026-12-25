# Write your MySQL query statement below
SELECT firstname,lastname,Address.city,Address.state
FROM Person
LEFT JOIN Address
ON Person.personId = Address.personId