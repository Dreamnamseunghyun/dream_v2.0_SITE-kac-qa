set date=%DATE%
for /f "tokens=1-3 delims=/- " %%a in ("%date%") do ( set vDate=%%a)
exp mseat/mseat@gmms_mseat file=D:\Project\dmp\gmms_%vDate%_day.dmp log=\Project\dmp\gmms_%vDate%_day.log