outer joins extends the capacity of queries to include handling of situations where you want to see information from tables 
even when no corresponding records esixt in the common column. in the esample table of game and city table
the corresponding column between the both table can be empty and you want to display the result no matter if the column is empty
thats where outer joins come into consideration, and its been divided into Left outer join and Right outer join and full outer join

SELECT g.yr, g.city, c.country
FROM games g
LEFT JOIN city c
ON g.city = c.name;


SELECT g.yr, g.city, c.country
FROM games g
RIGHT JOIN city c
ON g.city = c.name;

