# Client Intake and Follow-up System

A Java-based application for managing client enquiries. It allows users to create and maintain enquiries, prevent duplicate enquiry IDs, retrieve enquiry details, track enquiry statuses, and update enquiry statuses.

## Current Features

- Create enquiries with unique enquiry IDs.
- Validate enquiry IDs, descriptions and Customer Name.
- Assign a default NEW status to new enquiries.
- Find enquiries by ID.
- Check whether an enquiry exists.
- Retrieve all enquiries.
- Filter enquiries by status.
- Update enquiry statuses.
- Optional lookup: `findEnquiryById` returns `Optional<Enquiry>`.
- Strict lookup: `requireEnquiryById` returns an `Enquiry` or throws `EnquiryNotFoundException`.
- Custom validation: `InvalidEnquiryException` handles invalid enquiry input.
- Export a report on Enquiries
- Sorted Enquiry Report based on createdDate
- status-summary counts
- Automated unit tests using JUnit 5.

## Prerequisites

JDK 21 and Maven

## Build and Test

```
mvn clean test
mvn clean package
```

## Run the Application

```
java -cp target/classes com.freelance.app.App
```

## Package Structure

```
com.freelance.app   -> App.java -console to run application
com.freelance.domain    -> Customer.java, Employee.java, Enquiry.java, EnquiryStatus.java
com.freelance.service   -> EnquiryService.java
com.freelance.report    -> EnquiryReportWriter.java
com.freelance.exception -> EnquiryNotFoundException.java,InvalidEnquiryException.java
```


## Generated Report

target/enquiry-report.txt is a file, sorted oldest-first, and ignored by Git.

## Testing

Latest verification: 35 tests passed with mvn clean test.
EnquiryServiceTest.java covers core service operations, invalid inputs, Optional behavior, custom exceptions, and parameterized status checks.
EnquiryReportWriterTest.java checks EnquiryReportWriter.java for sorted enquiry report based on createdDate
CustomerTest.java Validates Customer object creation for Invalid Names.