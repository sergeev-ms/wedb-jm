DECLARE @date date
DECLARE @window integer

SET @date = #date
SET @window = #window


SELECT COUNT(A.ID) AS QTY
FROM WEDB_ACTIVITY A
WHERE A.DELETE_TS IS NULL AND A.TYPE_ACT = 'I'
	AND A.DATE_ACT BETWEEN DATEADD(MM, -@window, @date) AND @date
	AND A.COUNTRY_ID IN (%s)