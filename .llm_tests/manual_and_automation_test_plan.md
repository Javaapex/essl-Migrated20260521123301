**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `ProjectApplication`:
	* `main` method: assert `SpringApplication.run` is called with correct arguments
2. `AttendanceController`:
	* `buildSummary` method: assert correct string formatting
	* `sendAttendanceEmailHtml` method: assert correct email service usage
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert correct attendance controller usage
4. `AttendanceService`, `EmailService`, `WeeklyAttendanceReportService`, `AttendanceReportLogService`, `SoapClient`, `SoapParser`: unit test each method to ensure correct functionality

**Automated Test Plan**

1. Integration tests:
	* Test API endpoints (e.g., `/api/attendance`)
	* Test SOAP client functionality
2. Regression suite:
	* Test attendance service functionality
	* Test email service functionality
	* Test weekly attendance report service functionality
	* Test attendance report log service functionality
3. API checks:
	* Test API endpoint responses (e.g., HTTP status codes, response bodies)

**Manual Test Cases**

1. Top user flows:
	* User logs in and views attendance report
	* User submits attendance record
	* User views weekly attendance report
	* User views daily attendance email
2. Test cases:
	* Test attendance report generation
	* Test attendance record submission
	* Test weekly attendance report generation
	* Test daily attendance email generation

**Version-Migration Focus**

1. Tests likely to break due to dependency/runtime version changes:
	* Tests that use deprecated or removed APIs
	* Tests that rely on specific dependency versions
	* Tests that use outdated or removed libraries
	* Tests that assume specific runtime behavior

**Test Data**

1. Test data for attendance records
2. Test data for weekly attendance reports
3. Test data for daily attendance emails

**Test Environment**

1. Test environment setup (e.g., database, API endpoints)
2. Test environment configuration (e.g., API keys, database credentials)

**Test Schedule**

1. Test schedule for automated tests
2. Test schedule for manual tests
3. Test schedule for regression testing

**Test Coverage**

1. Test coverage for attendance service
2. Test coverage for email service
3. Test coverage for weekly attendance report service
4. Test coverage for attendance report log service

**Test Reporting**

1. Test reporting for automated tests
2. Test reporting for manual tests
3. Test reporting for regression testing

**Test Retest**

1. Test retest for failed tests
2. Test retest for tests with high test coverage