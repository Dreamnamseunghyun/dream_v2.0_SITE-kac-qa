set date=%DATE%
for /f "tokens=1-3 delims=/- " %%a in ("%date%") do ( set vDate=%%a)
exp dymos/dymos@gmms file=D:\GMMS_Service\bakcup_dmp\gmms_%vDate%_night.dmp log=D:\GMMS_Service\bakcup_dmp\gmms_%vDate%_night.log