DECLARE @dates varchar(MAX)
DECLARE @date date
DECLARE @datesTable table([date] date)
DECLARE @result table([DATE] varchar(10)
					,COUNTRY_ID uniqueidentifier
					,QTY integer)
DECLARE @countryIds varchar(max)
DECLARE @countryTable table([countryId] uniqueidentifier)

SET @dates = #dates;
SET @countryIds = #countryIds;

INSERT
INTO @datesTable
SELECT * FROM [dbo].Split(@dates, '|')

INSERT
INTO @countryTable
SELECT * FROM [dbo].Split(@countryIds, '|')

DECLARE CURSOR_ACT CURSOR FOR
		SELECT [date] from @datesTable
		OPEN CURSOR_ACT
				FETCH NEXT FROM CURSOR_ACT INTO @date
				WHILE @@FETCH_STATUS = 0
				BEGIN
					WITH ACTIVITY AS (
						SELECT [COUNTRY_ID]
								,TYPE_ACT
						FROM
							[dbo].[WEDB_ACTIVITY]
						WHERE TYPE_ACT = 'I' AND DELETE_TS IS NULL
							AND FORMAT(DATE_ACT, 'yyyy-MM') = FORMAT(@date, 'yyyy-MM')
							AND COUNTRY_ID IN (
								SELECT * FROM  @countryTable)
					),
					ACTIVITY_QTY AS (
						SELECT COUNTRY_ID, COUNT(*) AS QTY
						FROM ACTIVITY
						GROUP BY COUNTRY_ID
					)

					INSERT INTO @result
					SELECT FORMAT(@date, 'yyyy-MM') AS [DATE], C.countryId, ISNULL(A.QTY, 0)
					FROM @countryTable C
					LEFT JOIN ACTIVITY_QTY A ON A.COUNTRY_ID = C.countryId
                    UNION
					SELECT FORMAT(@date, 'yyyy-MM') AS [DATE], null, SUM(A.QTY)
					FROM ACTIVITY_QTY A

					FETCH NEXT FROM CURSOR_ACT INTO @date
				END
		CLOSE CURSOR_ACT
DEALLOCATE CURSOR_ACT;

WITH TOTAL AS (
	SELECT R.[DATE], R.COUNTRY_ID, C.[NAME] AS COUNTRY_NAME, R.QTY, SUM(R.QTY) OVER (PARTITION BY R.COUNTRY_ID) AS TOTAL_QTY
	FROM @result R
	LEFT JOIN COUNTRY_COUNTRY C ON C.ID = R.COUNTRY_ID
)
SELECT [DATE], COUNTRY_ID, COUNTRY_NAME, QTY
FROM TOTAL
WHERE TOTAL_QTY > 0