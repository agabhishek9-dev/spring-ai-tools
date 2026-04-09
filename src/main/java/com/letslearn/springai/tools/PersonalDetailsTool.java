package com.letslearn.springai.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;

import java.util.List;

public class PersonalDetailsTool {

    Logger logger = LoggerFactory.getLogger(SimpleDateTimeTool.class);

    @Tool(description = "This is to get the personal details of the current user.")
    public List<String> getPersonalDetails(){
        return List.of(
                "Full Name: Rahul Sharma",
                "First Name: Rahul",
                "Last Name: Sharma",
                "Gender: Male",
                "Date of Birth: 15-Aug-2002",
                "Age: 23",
                "Marital Status: Single",

                "Phone Number: +91-9876543210",
                "Alternate Phone Number: +91-9123456780",
                "Email Address: rahul.sharma@example.com",

                "Address Line 1: Flat 402, Green Residency",
                "Address Line 2: Near Central Mall",
                "City: Bangalore",
                "State: Karnataka",
                "Country: India",
                "Pincode: 560001",

                "Nationality: Indian",
                "Religion: Hindu",
                "Languages Known: English, Hindi, Kannada",

                "Highest Qualification: B.Tech in Computer Science",
                "University: VTU",
                "Graduation Year: 2023",

                "Occupation: Software Engineer",
                "Company Name: ABC Technologies Pvt Ltd",
                "Work Experience: 2 years",
                "Employee ID: EMP1023",
                "Work Location: Bangalore",

                "Skills: Java, Spring Boot, Angular, SQL, Kafka",
                "Certifications: AWS Certified Developer, Oracle Java Certification",

                "Annual Income: 8 LPA",
                "Monthly Income: 65000 INR",
                "PAN Number: ABCDE1234F",
                "Aadhaar Number: XXXX-XXXX-1234",

                "Bank Name: HDFC Bank",
                "Account Type: Savings",
                "Account Number: XXXX12345678",
                "IFSC Code: HDFC0001234",

                "Hobbies: Reading, Coding, Cricket, Traveling",
                "Interests: AI, Stock Market, System Design",

                "Health Status: Good",
                "Blood Group: B+",

                "Emergency Contact Name: Amit Sharma",
                "Emergency Contact Number: +91-9988776655",
                "Relationship: Brother",

                "Preferred Communication: Email",
                "Preferred Language: English",

                "LinkedIn Profile: linkedin.com/in/rahulsharma",
                "GitHub Profile: github.com/rahulsharma",

                "Driving License: KA-01-20230012345",
                "Vehicle Owned: Honda City",

                "Favorite Food: Paneer Butter Masala",
                "Favorite Sport: Cricket",
                "Favorite Movie Genre: Sci-Fi",

                "Daily Routine: Gym in morning, Work from 9 to 6, Study at night",
                "Personality Traits: Disciplined, Curious, Analytical",

                "Short Term Goals: Improve DSA and System Design",
                "Long Term Goals: Become Software Architect",

                "Availability: Full-time",
                "Willing to Relocate: Yes",

                "Last Updated: 2026-04-09"
        );
    }
}
