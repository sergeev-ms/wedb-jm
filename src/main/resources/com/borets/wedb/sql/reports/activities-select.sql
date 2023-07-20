DECLARE @dates varchar(MAX)
DECLARE @date date
DECLARE @datesTable table([date] date)
DECLARE @result table([DATE] varchar(10)
					,ACTIVITY_TYPE varchar(10)
					,QTY integer)

SET @dates = #dates;

INSERT
INTO @datesTable
SELECT * FROM [dbo].Split(@dates, '|')


DECLARE CURSOR_ACT CURSOR FOR
		SELECT [date] from @datesTable
		OPEN CURSOR_ACT
				FETCH NEXT FROM CURSOR_ACT INTO @date
				WHILE @@FETCH_STATUS = 0
				BEGIN
					WITH ACTIVITY AS (
						SELECT [COUNTRY_ID]
								,FORMAT(DATE_ACT, 'yyyy-MM') AS [DATE]
								,TYPE_ACT

						FROM
							[dbo].[WEDB_ACTIVITY]
						WHERE TYPE_ACT IN ('I', 'C', 'P', 'D')
							AND FORMAT(DATE_ACT, 'yyyy-MM') = FORMAT(@date, 'yyyy-MM')
							AND COUNTRY_ID IN (%s)
					)

					INSERT INTO @result
					SELECT @date, TYPE_ACT, COUNT(*)
					FROM ACTIVITY
					GROUP BY [DATE], TYPE_ACT
					FETCH NEXT FROM CURSOR_ACT INTO @date
				END
		CLOSE CURSOR_ACT
DEALLOCATE CURSOR_ACT

SELECT *
FROM @result