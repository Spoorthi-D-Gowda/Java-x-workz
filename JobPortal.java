class JobPortal {

    static String[] searchJobsByCompany(String companyName) {

        if (companyName == "Google") {
            return new String[]{
                "Site Reliability Engineer",
                "Search Algorithm Engineer",
                "Android Framework Engineer",
                "Cloud Infrastructure Architect",
                "AI Research Scientist",
                "Data Platform Engineer",
                "Security Operations Analyst",
                "UX Researcher",
                "Product Strategy Manager",
                "Privacy Compliance Specialist",
                "Technical Program Manager",
                "Ads Optimization Engineer",
                "TensorFlow Developer",
                "Chromium Developer",
                "YouTube Platform Engineer",
                "Machine Learning Engineer",
                "Backend API Engineer",
                "Kubernetes Specialist",
                "DevSecOps Engineer",
                "Solutions Architect"
            };
        }

        else if (companyName == "Microsoft") {
            return new String[]{
                "Azure Cloud Engineer",
                "Windows Kernel Developer",
                "Power BI Developer",
                "Dynamics 365 Consultant",
                "Cyber Defense Analyst",
                "C# Backend Developer",
                "Game Engine Developer",
                "Office 365 Support Engineer",
                "Cloud Security Architect",
                "DevOps Automation Engineer",
                "SharePoint Administrator",
                "AI Platform Engineer",
                "SQL Server DBA",
                "Edge Browser Developer",
                "Enterprise Solutions Consultant",
                "Infrastructure Support Engineer",
                "Platform Reliability Engineer",
                "Technical Evangelist",
                "Product Designer",
                "Cloud Migration Specialist"
            };
        }

        else if (companyName == "Amazon") {
            return new String[]{
                "AWS Cloud Engineer",
                "Fulfillment Operations Manager",
                "Supply Chain Analyst",
                "Prime Video Developer",
                "Alexa Skill Developer",
                "Logistics Optimization Engineer",
                "Data Engineering Lead",
                "Retail Category Manager",
                "DevOps Cloud Engineer",
                "Network Infrastructure Engineer",
                "E-commerce Platform Engineer",
                "Warehouse Automation Engineer",
                "Customer Experience Analyst",
                "Security Compliance Manager",
                "Digital Marketing Analyst",
                "Marketplace Solutions Architect",
                "Machine Learning Specialist",
                "Payment Systems Engineer",
                "Robotics Engineer",
                "Business Intelligence Engineer"
            };
        }

        else if (companyName == "Tata Consultancy Services") {
            return new String[]{
                "SAP Functional Consultant",
                "Mainframe Developer",
                "Java Enterprise Architect",
                "Banking Domain Analyst",
                "Insurance Process Consultant",
                "Oracle ERP Specialist",
                "Salesforce Developer",
                "Testing Automation Engineer",
                "Infrastructure Support Lead",
                "Cloud Migration Consultant",
                "ServiceNow Developer",
                "Data Warehouse Engineer",
                "Business Process Analyst",
                "Project Delivery Manager",
                "Application Support Engineer",
                "Cyber Risk Consultant",
                "IT Service Manager",
                "Digital Transformation Consultant",
                "Blockchain Developer",
                "AI Implementation Engineer"
            };
        }

        else if (companyName == "Infosys") {
            return new String[]{
                "Digital Experience Designer",
                "Java Microservices Developer",
                "FinTech Solutions Architect",
                "SAP S/4HANA Consultant",
                "DevOps CI/CD Engineer",
                "Cloud Security Engineer",
                "Automation Framework Developer",
                "Data Analytics Consultant",
                "RPA Developer",
                "Agile Scrum Master",
                "AI/ML Consultant",
                "Oracle Cloud Engineer",
                "Testing Lead",
                "Cybersecurity Analyst",
                "Big Data Engineer",
                "Technical Support Analyst",
                "ERP Implementation Consultant",
                "Solution Delivery Manager",
                "UX Strategy Consultant",
                "Enterprise Architect"
            };
        }
		        else if (companyName == "IBM") {
            return new String[]{
                "Hybrid Cloud Engineer","Mainframe Systems Architect",
                "Quantum Computing Researcher","Blockchain Developer",
                "AI Automation Engineer","Cyber Security Consultant",
                "Watson AI Specialist","Data Governance Analyst",
                "Cloud Integration Engineer","Enterprise Architect",
                "DevOps Consultant","Technical Account Manager",
                "Application Modernization Engineer","IT Infrastructure Specialist",
                "Storage Solutions Engineer","Red Hat Linux Engineer",
                "Business Transformation Consultant","Risk Analytics Specialist",
                "API Management Developer","Consulting Project Manager"
            };
        }

        else if (companyName == "Accenture") {
            return new String[]{
                "Digital Strategy Consultant","Cloud Transformation Lead",
                "SAP Integration Specialist","Oracle Cloud Architect",
                "Technology Delivery Lead","AI Strategy Consultant",
                "Metaverse Solutions Developer","Automation Consultant",
                "IT Governance Analyst","Security Compliance Consultant",
                "Data Engineering Manager","Enterprise Mobility Consultant",
                "CRM Solutions Architect","Blockchain Strategy Advisor",
                "Infrastructure Transformation Engineer","Business Operations Lead",
                "Intelligent Automation Developer","Cyber Risk Advisor",
                "Analytics Consultant","Program Management Lead"
            };
        }

        else if (companyName == "Capgemini") {
            return new String[]{
                "SAP HANA Developer","Cloud DevOps Engineer",
                "Application Services Consultant","Data Migration Specialist",
                "Digital Engineering Lead","AI Innovation Engineer",
                "Financial Systems Analyst","Testing Services Manager",
                "Azure Solutions Architect","IT Process Consultant",
                "Enterprise Application Developer","Automation Test Lead",
                "Cloud Security Specialist","Data Visualization Analyst",
                "Business Intelligence Consultant","Infrastructure Architect",
                "Agile Delivery Manager","Robotics Process Developer",
                "Cybersecurity Lead","Transformation Consultant"
            };
        }

        else if (companyName == "Oracle") {
            return new String[]{
                "Database Performance Engineer","OCI Cloud Architect",
                "Fusion Applications Consultant","Java Platform Developer",
                "Oracle ERP Analyst","Middleware Engineer",
                "PL/SQL Developer","Cloud Infrastructure Engineer",
                "SaaS Product Engineer","Technical Support Consultant",
                "Data Center Operations Lead","Enterprise Sales Engineer",
                "Security Patch Engineer","Cloud Migration Architect",
                "AI Applications Engineer","Autonomous DB Specialist",
                "API Integration Engineer","Systems Reliability Engineer",
                "Cloud Native Developer","DevOps Automation Specialist"
            };
        }

        else if (companyName == "Intel") {
            return new String[]{
                "Chip Design Engineer","Embedded Systems Developer",
                "Firmware Engineer","Semiconductor Process Engineer",
                "Hardware Validation Engineer","Microarchitecture Engineer",
                "AI Hardware Researcher","GPU Software Engineer",
                "FPGA Developer","Thermal Design Engineer",
                "Silicon Verification Engineer","Driver Development Engineer",
                "System Integration Engineer","Power Optimization Engineer",
                "Circuit Simulation Specialist","Hardware Security Engineer",
                "Network Processor Engineer","Computer Vision Engineer",
                "Platform Enablement Engineer","IoT Systems Engineer"
            };
        }

        else if (companyName == "NVIDIA") {
            return new String[]{
                "CUDA Developer","GPU Kernel Engineer",
                "Deep Learning Research Engineer","AI Infrastructure Engineer",
                "Graphics Driver Developer","Computer Vision Scientist",
                "Autonomous Vehicle Engineer","AI Platform Architect",
                "Parallel Computing Engineer","Simulation Software Engineer",
                "3D Rendering Engineer","Game Physics Engineer",
                "AI Compiler Developer","Data Center GPU Engineer",
                "Machine Learning Researcher","High Performance Computing Engineer",
                "TensorRT Developer","Robotics AI Engineer",
                "Visualization Software Engineer","Neural Network Engineer"
            };
        }

        else if (companyName == "Adobe") {
            return new String[]{
                "Creative Cloud Engineer","UI Experience Designer",
                "Photoshop Plugin Developer","Marketing Cloud Consultant",
                "Frontend Framework Engineer","Content Automation Engineer",
                "UX Research Specialist","Video Platform Engineer",
                "PDF Solutions Developer","Security Software Engineer",
                "Cloud Document Engineer","Digital Media Architect",
                "Product Analytics Specialist","Mobile App Developer",
                "AI Design Engineer","Graphic Rendering Engineer",
                "SaaS Platform Engineer","Customer Experience Analyst",
                "Enterprise Integration Developer","Creative Systems Architect"
            };
        }

        else if (companyName == "Salesforce") {
            return new String[]{
                "Salesforce Administrator","Apex Developer",
                "Lightning Web Component Developer","CRM Implementation Consultant",
                "Marketing Cloud Specialist","Sales Cloud Consultant",
                "Service Cloud Engineer","Salesforce Architect",
                "Integration Developer","Data Migration Specialist",
                "Platform Developer","Technical Delivery Manager",
                "DevOps Release Engineer","CRM Solutions Consultant",
                "Customer Success Engineer","Business Process Analyst",
                "Security Compliance Specialist","Salesforce QA Engineer",
                "Field Service Consultant","Cloud Solutions Engineer"
            };
        }

        else if (companyName == "PayPal") {
            return new String[]{
                "Payment Systems Engineer","Fraud Detection Analyst",
                "Risk Management Specialist","Financial Data Engineer",
                "Transaction Monitoring Analyst","API Integration Developer",
                "Cyber Security Engineer","FinTech Platform Architect",
                "Digital Wallet Engineer","Backend Payment Developer",
                "Compliance Risk Analyst","Cloud Platform Engineer",
                "Customer Insights Analyst","Mobile Payment Engineer",
                "DevOps Infrastructure Engineer","Blockchain Payment Specialist",
                "Security Operations Analyst","Microservices Developer",
                "Settlement Systems Engineer","Product Innovation Manager"
            };
        }

        else if (companyName == "Stripe") {
            return new String[]{
                "FinTech API Developer","Payment Gateway Engineer",
                "Fraud Prevention Specialist","Billing Platform Engineer",
                "Cloud Native Developer","Infrastructure Reliability Engineer",
                "Financial Systems Architect","Security Compliance Analyst",
                "Data Analytics Engineer","Backend Platform Engineer",
                "API Product Manager","Platform Security Engineer",
                "Payment Integration Specialist","Risk Systems Engineer",
                "Customer Engineering Lead","Technical Support Engineer",
                "Financial Operations Analyst","Developer Relations Engineer",
                "Scalable Systems Engineer","SaaS Platform Architect"
            };
        }
		else if (companyName == "Dell Technologies") {
    return new String[]{
        "Infrastructure Solutions Engineer",
        "Cloud Platform Architect",
        "Storage Systems Engineer",
        "Server Deployment Specialist",
        "Enterprise Support Engineer",
        "Cyber Recovery Engineer",
        "Virtualization Engineer",
        "Hardware Validation Specialist",
        "IT Operations Analyst",
        "Edge Computing Engineer",
        "Data Center Technician",
        "Cloud Migration Specialist",
        "Backup Solutions Engineer",
        "Systems Integration Engineer",
        "Product Security Analyst",
        "Firmware Developer",
        "Technical Solutions Consultant",
        "Platform Reliability Engineer",
        "IT Services Manager",
        "Enterprise Architect"
    };
}

else if (companyName == "Cisco") {
    return new String[]{
        "Network Security Engineer",
        "Routing and Switching Specialist",
        "Collaboration Solutions Architect",
        "Wireless Network Engineer",
        "Cyber Defense Analyst",
        "Cloud Networking Engineer",
        "Data Center Network Architect",
        "IoT Solutions Engineer",
        "Firewall Engineer",
        "Technical Support Specialist",
        "Infrastructure Automation Engineer",
        "Security Compliance Analyst",
        "VoIP Engineer",
        "Enterprise Account Engineer",
        "DevNet Developer",
        "Network Operations Manager",
        "Systems Engineer",
        "Telecom Architect",
        "Cloud Security Consultant",
        "Field Network Engineer"
    };
}

else if (companyName == "HP") {
    return new String[]{
        "Printing Solutions Engineer",
        "Hardware Design Specialist",
        "Workstation Engineer",
        "Firmware Test Engineer",
        "Enterprise Support Analyst",
        "IT Asset Manager",
        "Cloud Print Architect",
        "Cybersecurity Specialist",
        "Device Management Engineer",
        "Systems Reliability Engineer",
        "Product Lifecycle Manager",
        "Data Analytics Specialist",
        "Technical Account Manager",
        "Cloud Services Engineer",
        "Infrastructure Architect",
        "Field Support Engineer",
        "Software Validation Engineer",
        "Platform Development Engineer",
        "IT Consultant",
        "Operations Program Manager"
    };
}
else if (companyName == "Tesla") {
    return new String[]{"Autonomous Driving Engineer","Battery Systems Engineer","Vehicle Software Developer",
    "Embedded Firmware Engineer","Robotics Engineer","Energy Storage Architect","Manufacturing Automation Engineer",
    "Power Electronics Engineer","Supply Chain Analyst","AI Vision Engineer","Control Systems Engineer",
    "Embedded Linux Developer","Simulation Engineer","Vehicle Safety Engineer","Data Platform Engineer",
    "Charging Infrastructure Engineer","Mechanical Design Engineer","Quality Assurance Engineer",
    "Product Validation Engineer","R&D Engineer"};
}
else if (companyName == "SpaceX") {
    return new String[]{"Rocket Propulsion Engineer","Avionics Systems Engineer","Launch Operations Specialist",
    "Spacecraft Integration Engineer","Mission Control Analyst","Telemetry Systems Engineer",
    "Orbital Mechanics Engineer","Guidance Navigation Engineer","Flight Software Developer",
    "Payload Integration Engineer","Cryogenic Systems Engineer","Aerospace Structural Engineer",
    "Ground Systems Engineer","Satellite Communications Engineer","Recovery Operations Engineer",
    "Manufacturing Process Engineer","Propellant Systems Engineer","Spacecraft Testing Engineer",
    "Launch Pad Automation Engineer","Mission Assurance Engineer"};
}

else if (companyName == "BMW") {
    return new String[]{"Automotive Design Engineer","Vehicle Dynamics Engineer","Powertrain Specialist",
    "Hybrid Systems Engineer","Autonomous Vehicle Developer","Automotive Software Architect",
    "Quality Control Engineer","Manufacturing Automation Specialist","Supply Chain Planner",
    "Electrical Systems Engineer","Chassis Development Engineer","Safety Systems Engineer",
    "Infotainment Software Engineer","Vehicle Testing Engineer","Production Line Engineer",
    "Industrial Robotics Engineer","Materials Research Engineer","Aftermarket Support Engineer",
    "Emission Control Specialist","Automotive Cybersecurity Engineer"};
}

else if (companyName == "Goldman Sachs") {
    return new String[]{"Investment Banking Analyst","Equity Research Associate","Risk Modeling Specialist",
    "Quantitative Analyst","Derivatives Trader","Financial Compliance Officer",
    "Portfolio Management Analyst","Wealth Advisory Consultant","Algorithmic Trading Engineer",
    "Treasury Operations Analyst","Financial Data Scientist","Capital Markets Analyst",
    "Corporate Finance Associate","Credit Risk Analyst","Asset Management Specialist",
    "Regulatory Reporting Analyst","Mergers and Acquisitions Analyst","Fixed Income Strategist",
    "Financial Planning Manager","Private Equity Analyst"};
}

else if (companyName == "Pfizer") {
    return new String[]{"Clinical Research Scientist","Pharmaceutical Formulation Chemist",
    "Drug Safety Specialist","Regulatory Affairs Manager","Biostatistician",
    "Medical Affairs Consultant","Pharmacovigilance Analyst","Laboratory Validation Scientist",
    "Vaccine Development Researcher","Quality Assurance Pharmacist",
    "Manufacturing Compliance Officer","Microbiology Research Scientist",
    "Medical Information Specialist","Clinical Trial Coordinator",
    "Bioprocess Engineer","Pharmaceutical Production Manager",
    "Healthcare Data Analyst","Drug Stability Analyst",
    "Medical Writing Specialist","Toxicology Researcher"};
}

else if (companyName == "Airbus") {
    return new String[]{"Aircraft Design Engineer","Aerodynamics Analyst","Flight Test Engineer",
    "Cabin Systems Engineer","Avionics Integration Specialist","Structural Analysis Engineer",
    "Aircraft Maintenance Planner","Propulsion Systems Engineer","Composite Materials Engineer",
    "Airframe Manufacturing Engineer","Safety Certification Engineer",
    "Aircraft Simulation Engineer","Ground Support Systems Engineer",
    "Aviation Quality Inspector","Flight Operations Analyst",
    "Aerospace Project Manager","Aircraft Performance Engineer",
    "Systems Modeling Engineer","Aircraft Interior Designer",
    "Airworthiness Compliance Specialist"};
}

else if (companyName == "Netflix") {
    return new String[]{"Streaming Platform Engineer","Content Recommendation Scientist",
    "Video Encoding Specialist","Production Technology Engineer",
    "Digital Media Analyst","Cloud Streaming Architect",
    "User Experience Researcher","Content Licensing Analyst",
    "Platform Reliability Engineer","Data Personalization Engineer",
    "Subscriber Insights Analyst","Mobile Streaming Developer",
    "Media Security Engineer","Content Delivery Network Engineer",
    "Interactive Media Developer","Platform Optimization Engineer",
    "A/B Testing Analyst","Backend Microservices Developer",
    "Streaming Infrastructure Engineer","Digital Content Strategist"};
}

else if (companyName == "Twitter") {
    return new String[]{"Social Media Platform Engineer","Trust and Safety Analyst",
    "Content Moderation Specialist","API Platform Developer",
    "Real-Time Systems Engineer","Data Pipeline Engineer",
    "Community Engagement Manager","Mobile Platform Developer",
    "Social Analytics Scientist","Spam Detection Engineer",
    "Machine Learning Moderator","Ad Platform Engineer",
    "Frontend Interaction Developer","Network Scalability Engineer",
    "Product Growth Analyst","User Research Specialist",
    "Distributed Systems Engineer","Content Strategy Analyst",
    "Platform Integrity Engineer","Engagement Optimization Analyst"};
}

else if (companyName == "Uber") {
    return new String[]{"Ride Matching Algorithm Engineer","Driver Operations Manager",
    "Mobility Data Analyst","Maps Integration Engineer",
    "Trip Pricing Strategist","Autonomous Fleet Engineer",
    "Driver Support Specialist","Location Intelligence Engineer",
    "Fleet Optimization Analyst","Marketplace Operations Manager",
    "Logistics Systems Engineer","Safety Systems Engineer",
    "Urban Mobility Planner","Routing Optimization Engineer",
    "Backend Ride Services Developer","Demand Forecasting Analyst",
    "Payment Processing Engineer","Operations Strategy Analyst",
    "Mobility UX Designer","Driver Experience Manager"};
}

else if (companyName == "Airbnb") {
    return new String[]{"Hospitality Platform Engineer","Host Success Manager",
    "Travel Experience Designer","Booking Platform Developer",
    "Trust and Safety Specialist","Property Verification Analyst",
    "Community Support Engineer","Pricing Strategy Analyst",
    "Travel Data Scientist","Mobile Booking Developer",
    "Marketplace Integrity Engineer","Guest Experience Analyst",
    "Content Review Specialist","Payments Operations Engineer",
    "Travel Risk Analyst","Localization Engineer",
    "User Growth Strategist","Platform Operations Analyst",
    "Backend Marketplace Developer","Search Ranking Engineer"};
}

else if (companyName == "Spotify") {
    return new String[]{"Music Recommendation Engineer","Audio Streaming Developer",
    "Playlist Curation Analyst","Sound Engineering Specialist",
    "Music Metadata Analyst","Streaming Data Engineer",
    "Podcast Platform Developer","Artist Insights Analyst",
    "Audio Compression Engineer","Music Licensing Analyst",
    "Content Discovery Engineer","User Behavior Analyst",
    "Music Personalization Scientist","Audio Infrastructure Engineer",
    "Playback Optimization Engineer","Mobile Audio Developer",
    "Digital Rights Manager","Sound Quality Analyst",
    "Ad Audio Platform Engineer","Music Analytics Engineer"};
}
else if (companyName == "Johnson & Johnson") {
    return new String[]{"Medical Device Engineer","Regulatory Compliance Specialist","Clinical Data Manager",
    "Pharmaceutical QA Analyst","Healthcare Product Manager","Biotechnology Researcher",
    "Medical Affairs Manager","Drug Development Scientist","Laboratory Operations Lead",
    "Pharmacology Research Associate","Health Policy Analyst","Bioprocess Technician",
    "Medical Equipment Designer","Supply Chain Pharmacist","Patient Safety Officer",
    "Medical Marketing Strategist","Healthcare Analytics Specialist","Biomedical Validation Engineer",
    "Drug Manufacturing Supervisor","Clinical Documentation Specialist"};
}

else if (companyName == "ExxonMobil") {
    return new String[]{"Petroleum Engineer","Drilling Operations Specialist","Reservoir Analyst",
    "Energy Trading Analyst","Offshore Platform Engineer","Pipeline Integrity Engineer",
    "Refinery Process Engineer","Environmental Compliance Officer","Energy Risk Analyst",
    "Oilfield Services Coordinator","Geoscience Researcher","Chemical Processing Engineer",
    "Well Testing Engineer","Energy Logistics Planner","Safety Systems Coordinator",
    "Carbon Capture Engineer","Upstream Production Analyst","Mechanical Maintenance Engineer",
    "Exploration Data Scientist","Energy Economics Analyst"};
}

else if (companyName == "Shell") {
    return new String[]{"Energy Transition Engineer","Offshore Installation Manager","Gas Processing Engineer",
    "Sustainability Analyst","Refining Technology Specialist","Energy Storage Engineer",
    "Petrochemical Plant Engineer","Pipeline Design Specialist","Environmental Risk Consultant",
    "Hydrogen Systems Engineer","Marine Operations Engineer","Energy Market Strategist",
    "Drilling Fluids Engineer","Well Intervention Specialist","Energy Policy Advisor",
    "Process Safety Engineer","Exploration Geologist","Oil Trading Analyst",
    "Renewable Energy Planner","Terminal Operations Manager"};
}

else if (companyName == "Siemens") {
    return new String[]{"Industrial Automation Engineer","PLC Programmer","Smart Grid Specialist",
    "Rail Systems Engineer","Digital Twin Developer","Manufacturing Systems Architect",
    "Building Automation Engineer","Power Distribution Specialist","Control Systems Designer",
    "Electromechanical Engineer","Industry 4.0 Consultant","Energy Systems Planner",
    "Process Optimization Engineer","Automation Commissioning Engineer","Industrial IoT Developer",
    "Robotics Systems Integrator","Smart Infrastructure Engineer","Electrical Protection Engineer",
    "Factory Simulation Engineer","Technical Project Engineer"};
}

else if (companyName == "Philips") {
    return new String[]{"Medical Imaging Engineer","Healthcare Solutions Consultant",
    "Diagnostic Systems Developer","Clinical Applications Specialist",
    "Radiology Systems Engineer","Patient Monitoring Engineer",
    "Medical Equipment Software Developer","Healthcare IT Architect",
    "Biomedical Service Engineer","Imaging Systems Analyst",
    "Clinical Workflow Consultant","Healthcare UX Designer",
    "Digital Pathology Specialist","Therapeutic Devices Engineer",
    "Healthcare Data Engineer","Product Lifecycle Specialist",
    "Medical Hardware Designer","Clinical Support Engineer",
    "Hospital Integration Engineer","Health Technology Strategist"};
}

else if (companyName == "PepsiCo") {
    return new String[]{"Food Quality Assurance Manager","Beverage Production Engineer",
    "Supply Chain Optimization Analyst","Brand Marketing Executive",
    "Flavor Development Scientist","Manufacturing Line Supervisor",
    "Food Safety Specialist","Logistics Distribution Planner",
    "Product Innovation Manager","Retail Sales Analyst",
    "Procurement Operations Lead","Consumer Insights Analyst",
    "Packaging Development Engineer","Plant Maintenance Manager",
    "Food Technology Researcher","Operations Excellence Manager",
    "Sustainability Program Manager","Route Planning Analyst",
    "Inventory Control Specialist","Market Expansion Strategist"};
}

else if (companyName == "Coca-Cola") {
    return new String[]{"Bottling Plant Engineer","Carbonation Systems Specialist",
    "Brand Strategy Manager","Global Supply Planner",
    "Quality Testing Analyst","Product Formulation Chemist",
    "Distribution Network Engineer","Cold Chain Logistics Manager",
    "Retail Operations Executive","Production Efficiency Analyst",
    "Flavor Research Specialist","Customer Relations Manager",
    "Packaging Quality Engineer","Manufacturing Process Analyst",
    "Sustainability Analyst","Sales Territory Manager",
    "Procurement Strategist","Food Compliance Auditor",
    "Route Operations Supervisor","Beverage Innovation Engineer"};
}

else if (companyName == "Toyota") {
    return new String[]{"Hybrid Engine Developer","Automotive Assembly Engineer",
    "Lean Manufacturing Consultant","Vehicle Testing Specialist",
    "Quality Systems Engineer","Production Planning Manager",
    "Automotive Electronics Engineer","Chassis Design Engineer",
    "Manufacturing Robotics Specialist","Supply Network Analyst",
    "Vehicle Performance Analyst","Factory Operations Engineer",
    "Product Safety Engineer","Automotive Diagnostics Engineer",
    "Mobility Systems Researcher","Plant Engineering Manager",
    "Emission Testing Engineer","Automotive Software Tester",
    "Powertrain Systems Engineer","Automotive Production Lead"};
}

else if (companyName == "Procter & Gamble") {
    return new String[]{"Consumer Product Developer","Brand Management Analyst",
    "Manufacturing Systems Engineer","Quality Control Specialist",
    "Global Procurement Manager","Packaging Design Engineer",
    "Customer Analytics Consultant","Market Research Manager",
    "Production Planning Analyst","Retail Strategy Executive",
    "Product Safety Specialist","Distribution Operations Lead",
    "Consumer Insights Manager","Inventory Planning Specialist",
    "Supply Chain Strategist","Plant Operations Supervisor",
    "Sustainability Initiatives Manager","Product Lifecycle Analyst",
    "Merchandising Specialist","Business Intelligence Analyst"};
}

else if (companyName == "L'Oreal") {
    return new String[]{"Cosmetic Formulation Chemist","Beauty Product Developer",
    "Dermatology Research Specialist","Luxury Brand Strategist",
    "Retail Operations Executive","Skincare Innovation Scientist",
    "Digital Beauty Analyst","Cosmetics Compliance Officer",
    "Global Marketing Manager","Product Packaging Designer",
    "Consumer Behavior Analyst","Supply Network Planner",
    "Quality Assurance Chemist","Brand Communications Lead",
    "E-commerce Strategy Manager","Salon Business Consultant",
    "Haircare Research Scientist","Product Testing Specialist",
    "Beauty Technology Engineer","Cosmetic Production Manager"};
}
else if (companyName == "Mastercard") {
    return new String[]{"Card Network Security Engineer","Digital Payments Analyst","Fraud Intelligence Specialist",
    "Transaction Monitoring Engineer","Financial Risk Consultant","Payment Gateway Architect",
    "Compliance Systems Analyst","Blockchain Payment Engineer","Credit Scoring Analyst",
    "API Banking Integration Developer","Secure Authentication Engineer","Global Settlements Analyst",
    "Card Issuance Operations Manager","Payment Infrastructure Engineer","Cyber Threat Analyst",
    "Regulatory Technology Specialist","Digital Wallet Engineer","Merchant Solutions Consultant",
    "Financial Data Security Architect","Payment Platform Reliability Engineer"};
}

else if (companyName == "Visa") {
    return new String[]{"Global Transaction Analyst","Payment Processing Engineer","Fraud Prevention Scientist",
    "FinTech Integration Consultant","Merchant Risk Analyst","Cross-Border Payments Specialist",
    "Secure Network Architect","Authorization Systems Engineer","Payment Compliance Officer",
    "Financial Crime Analyst","Digital Currency Engineer","Issuer Solutions Manager",
    "API Platform Engineer","Settlement Systems Architect","Tokenization Specialist",
    "Network Operations Engineer","Card Services Consultant","Risk Scoring Developer",
    "Cyber Intelligence Engineer","Payment Strategy Analyst"};
}

else if (companyName == "Morgan Stanley") {
    return new String[]{"Equity Derivatives Analyst","Wealth Management Advisor","Financial Modeling Specialist",
    "Risk Assessment Quant","Investment Portfolio Analyst","Structured Products Engineer",
    "Capital Markets Associate","Treasury Strategy Analyst","Private Banking Consultant",
    "Algorithmic Trading Developer","Market Data Engineer","Asset Allocation Strategist",
    "Compliance Risk Officer","Corporate Finance Associate","Credit Portfolio Manager",
    "Financial Technology Engineer","Trade Surveillance Analyst","Investment Research Associate",
    "M&A Advisory Analyst","Liquidity Risk Specialist"};
}

else if (companyName == "JP Morgan") {
    return new String[]{"Investment Strategy Consultant","Global Markets Analyst","Financial Engineering Specialist",
    "Treasury Operations Manager","Risk Analytics Developer","Corporate Banking Officer",
    "Quantitative Research Analyst","Derivatives Pricing Engineer","Compliance Monitoring Analyst",
    "Asset Servicing Specialist","Wealth Advisory Associate","Trade Operations Analyst",
    "FinTech Product Manager","Capital Advisory Consultant","Credit Derivatives Analyst",
    "Investment Risk Consultant","Market Surveillance Engineer","Financial Planning Consultant",
    "Private Equity Analyst","Global Custody Specialist"};
}

else if (companyName == "HSBC") {
    return new String[]{"Retail Banking Analyst","Global Trade Finance Specialist","AML Compliance Officer",
    "Corporate Treasury Manager","Financial Crime Investigator","Credit Risk Officer",
    "Relationship Banking Manager","Digital Banking Engineer","Transaction Services Analyst",
    "International Payments Specialist","Wealth Portfolio Manager","Operational Risk Consultant",
    "Banking Data Analyst","Customer Due Diligence Officer","Trade Risk Analyst",
    "Lending Operations Specialist","Foreign Exchange Trader","Investment Advisory Manager",
    "Securities Services Analyst","Financial Systems Consultant"};
}

else if (companyName == "Deutsche Bank") {
    return new String[]{"Global Banking Analyst","Securities Trading Specialist","Risk Reporting Analyst",
    "Fixed Income Strategist","Financial Markets Engineer","Compliance Operations Lead",
    "Capital Markets Consultant","Treasury Analytics Specialist","Structured Finance Associate",
    "Wealth Management Officer","Derivatives Risk Manager","Corporate Lending Analyst",
    "Financial Regulation Advisor","Trade Processing Engineer","Market Operations Analyst",
    "Financial Controls Specialist","Private Banking Associate","Financial Reporting Analyst",
    "Investment Advisory Specialist","RegTech Engineer"};
}

else if (companyName == "Air India") {
    return new String[]{"Flight Operations Officer","Aviation Safety Manager","Aircraft Dispatch Specialist",
    "Cabin Crew Supervisor","Ground Handling Coordinator","Flight Scheduling Analyst",
    "Aircraft Maintenance Planner","Air Traffic Liaison Officer","Airport Operations Manager",
    "Cargo Operations Analyst","Aviation Compliance Specialist","In-Flight Services Manager",
    "Fleet Management Engineer","Customer Travel Advisor","Route Planning Analyst",
    "Aviation Logistics Specialist","Crew Resource Manager","Technical Services Engineer",
    "Passenger Experience Analyst","Airport Services Supervisor"};
}

else if (companyName == "Emirates") {
    return new String[]{"International Flight Dispatcher","Aviation Catering Manager","Cabin Safety Trainer",
    "Airport Lounge Manager","Airline Revenue Analyst","Ground Operations Engineer",
    "Fleet Planning Analyst","Passenger Services Executive","Aircraft Performance Engineer",
    "Travel Experience Designer","Flight Training Coordinator","Cargo Logistics Planner",
    "Aviation Compliance Auditor","Ticketing Systems Analyst","Airline Network Planner",
    "Aircraft Engineering Specialist","Baggage Handling Supervisor","Flight Scheduling Manager",
    "Airport Security Officer","Aviation Technology Consultant"};
}

else if (companyName == "Boeing") {
    return new String[]{"Aircraft Structural Engineer","Aerospace Systems Architect","Defense Program Analyst",
    "Avionics Testing Engineer","Space Systems Designer","Flight Control Engineer",
    "Aviation Software Developer","Composite Materials Engineer","Aircraft Assembly Planner",
    "Defense Logistics Specialist","Aerospace Quality Inspector","Flight Simulation Engineer",
    "Aircraft Systems Analyst","Satellite Program Engineer","Aerospace Manufacturing Lead",
    "Propulsion Systems Engineer","Aviation Certification Specialist","Military Systems Engineer",
    "Aerospace Research Analyst","Engineering Program Manager"};
}

else if (companyName == "Lockheed Martin") {
    return new String[]{"Defense Systems Engineer","Missile Guidance Specialist","Satellite Communications Engineer",
    "Cyber Defense Architect","Aerospace Security Analyst","Weapons Systems Integrator",
    "Defense Project Manager","Naval Systems Engineer","Military Software Developer",
    "Radar Systems Specialist","Intelligence Systems Analyst","Aerospace Manufacturing Engineer",
    "Defense Compliance Officer","Autonomous Systems Engineer","Flight Systems Analyst",
    "Spacecraft Mission Engineer","Defense Logistics Coordinator","Security Clearance Officer",
    "Aviation Research Engineer","Strategic Defense Consultant"};
}

else if (companyName == "Snapchat") {
    return new String[]{"Augmented Reality Developer","Snap Lens Designer","Content Moderation Analyst",
    "Mobile UI Engineer","Social Engagement Strategist","Real-Time Messaging Engineer",
    "Digital Advertising Analyst","User Growth Manager","Media Platform Developer",
    "Creative Content Engineer","Ad Monetization Specialist","User Retention Analyst",
    "Camera Software Engineer","Data Insights Scientist","Social Media UX Researcher",
    "Brand Partnership Manager","Community Safety Officer","Backend Messaging Engineer",
    "Performance Optimization Engineer","Influencer Marketing Strategist"};
}

else if (companyName == "Pinterest") {
    return new String[]{"Visual Search Engineer","Content Curation Analyst","Creative Discovery Scientist",
    "Mobile Experience Developer","Ad Campaign Analyst","Search Ranking Engineer",
    "User Engagement Specialist","Data Personalization Engineer","Growth Strategy Analyst",
    "Digital Trends Researcher","Platform Integrity Engineer","Community Manager",
    "Backend Discovery Developer","Content Moderation Lead","UX Strategy Consultant",
    "Analytics Insights Manager","Ad Optimization Engineer","Social Platform Designer",
    "Marketing Performance Analyst","Data Experimentation Engineer"};
}

else if (companyName == "Red Bull") {
    return new String[]{"Sports Marketing Manager","Event Logistics Coordinator","Brand Activation Specialist",
    "Athlete Relations Manager","Digital Campaign Strategist","Sponsorship Analyst",
    "Product Distribution Manager","Retail Expansion Executive","Performance Marketing Analyst",
    "Event Production Manager","Promotions Specialist","Supply Network Planner",
    "Consumer Insights Analyst","Creative Branding Designer","Sales Territory Executive",
    "Global Events Coordinator","Media Strategy Manager","Product Sampling Supervisor",
    "Field Marketing Executive","Brand Analytics Consultant"};
}

else if (companyName == "Nike") {
    return new String[]{"Footwear Design Engineer","Sportswear Product Developer","Athlete Performance Analyst",
    "Global Brand Strategist","Retail Merchandising Specialist","Supply Chain Planner",
    "Sports Marketing Consultant","Digital Commerce Manager","Apparel Innovation Scientist",
    "Store Operations Manager","Customer Experience Designer","Sustainability Analyst",
    "Product Testing Specialist","Athlete Relations Executive","Footwear Materials Engineer",
    "E-commerce Platform Developer","Logistics Operations Manager","Performance Analytics Engineer",
    "Brand Campaign Manager","Product Line Manager"};
}

else if (companyName == "Adidas") {
    return new String[]{"Sports Apparel Designer","Retail Strategy Manager","Product Innovation Engineer",
    "Athletic Performance Analyst","Footwear Testing Engineer","Global Brand Executive",
    "Digital Marketing Analyst","Sustainability Program Lead","Store Expansion Planner",
    "Product Lifecycle Manager","Supply Network Coordinator","Consumer Trend Analyst",
    "Sports Equipment Developer","E-commerce Optimization Manager","Quality Control Specialist",
    "Brand Experience Manager","Distribution Operations Analyst","Athlete Sponsorship Manager",
    "Product Merchandising Specialist","Creative Campaign Designer"};
}

else if (companyName == "Zara") {
    return new String[]{"Fashion Trend Analyst","Retail Operations Manager","Apparel Production Planner",
    "Inventory Allocation Specialist","Visual Merchandising Designer","Supply Chain Analyst",
    "Store Layout Planner","Quality Inspection Manager","Fashion Buying Executive",
    "Logistics Distribution Coordinator","Product Sampling Specialist","Brand Marketing Manager",
    "Textile Design Engineer","E-commerce Sales Analyst","Customer Experience Manager",
    "Store Expansion Consultant","Product Forecasting Analyst","Creative Styling Advisor",
    "Fashion Sourcing Specialist","Global Retail Strategist"};
}

else if (companyName == "H&M") {
    return new String[]{"Apparel Design Specialist","Sustainable Fashion Analyst","Retail Inventory Planner",
    "Store Operations Supervisor","Fashion Merchandising Analyst","Supply Network Manager",
    "Product Development Executive","Quality Compliance Officer","Digital Commerce Specialist",
    "Brand Promotion Manager","Customer Service Lead","Global Sourcing Coordinator",
    "Visual Store Designer","Fashion Forecast Analyst","Retail Sales Strategist",
    "Logistics Operations Planner","Apparel Manufacturing Specialist","Marketing Communications Lead",
    "Product Distribution Analyst","Creative Campaign Planner"};
}

else if (companyName == "Walmart") {
    return new String[]{"Retail Operations Manager","Store Logistics Planner","Inventory Control Analyst",
    "Supply Chain Engineer","Category Management Specialist","Distribution Center Manager",
    "E-commerce Platform Analyst","Retail Pricing Strategist","Customer Insights Manager",
    "Warehouse Automation Engineer","Product Procurement Analyst","Merchandising Executive",
    "Omnichannel Experience Designer","Store Expansion Planner","Retail Technology Engineer",
    "Fulfillment Center Supervisor","Demand Forecasting Analyst","Vendor Relations Manager",
    "Retail Analytics Engineer","Operations Excellence Consultant"};
}

else if (companyName == "Target") {
    return new String[]{"Store Experience Manager","Retail Buying Analyst","Supply Distribution Planner",
    "Merchandising Strategy Executive","E-commerce Experience Designer","Inventory Optimization Specialist",
    "Warehouse Planning Engineer","Customer Engagement Manager","Product Development Analyst",
    "Retail Analytics Consultant","Store Operations Engineer","Vendor Sourcing Specialist",
    "Digital Campaign Manager","Logistics Performance Analyst","Brand Partnerships Executive",
    "Retail Financial Analyst","Product Line Strategist","Operations Improvement Manager",
    "Customer Journey Analyst","Category Insights Specialist"};
}
else if (companyName == "Costco") {
    return new String[]{"Warehouse Operations Manager","Bulk Procurement Specialist","Inventory Flow Analyst",
    "Membership Services Executive","Retail Pricing Analyst","Distribution Center Planner",
    "Cold Storage Supervisor","Supply Forecasting Analyst","Store Layout Designer",
    "Logistics Network Engineer","Vendor Coordination Manager","Retail Compliance Officer",
    "Product Sampling Coordinator","E-commerce Fulfillment Analyst","Wholesale Marketing Manager",
    "Store Technology Specialist","Inventory Audit Supervisor","Category Buying Executive",
    "Customer Loyalty Analyst","Operations Efficiency Manager"};
}

else if (companyName == "IKEA") {
    return new String[]{"Furniture Design Engineer","Store Planning Specialist","Supply Chain Designer",
    "Flat-Pack Packaging Engineer","Retail Space Architect","Customer Experience Manager",
    "Product Assembly Specialist","Global Sourcing Manager","Sustainability Designer",
    "Home Furnishing Consultant","Warehouse Logistics Engineer","Product Development Analyst",
    "Inventory Optimization Planner","Retail Sales Strategist","Showroom Coordinator",
    "Interior Design Advisor","Distribution Network Analyst","Store Operations Engineer",
    "Retail Expansion Consultant","Product Quality Auditor"};
}

else if (companyName == "Starbucks") {
    return new String[]{"Beverage Innovation Specialist","Store Operations Manager","Coffee Roasting Expert",
    "Supply Chain Coordinator","Retail Experience Designer","Customer Loyalty Manager",
    "Store Development Planner","Food Safety Officer","Barista Training Manager",
    "Product Sourcing Analyst","Global Brand Strategist","Distribution Center Supervisor",
    "Menu Development Consultant","Quality Assurance Auditor","Retail Performance Analyst",
    "Digital Ordering Specialist","Store Marketing Executive","Inventory Control Manager",
    "Procurement Specialist","Operations Excellence Lead"};
}

else if (companyName == "McDonald's") {
    return new String[]{"Restaurant Operations Manager","Food Safety Inspector","Franchise Development Officer",
    "Supply Network Planner","Menu Innovation Analyst","Quick Service Training Manager",
    "Kitchen Automation Specialist","Customer Service Executive","Drive-Thru Operations Manager",
    "Procurement Logistics Analyst","Global Sourcing Consultant","Retail Expansion Planner",
    "Brand Communications Manager","Restaurant Performance Analyst","Distribution Supervisor",
    "Product Quality Specialist","Marketing Campaign Executive","Franchise Compliance Auditor",
    "Operations Strategy Analyst","Inventory Systems Engineer"};
}

else if (companyName == "KFC") {
    return new String[]{"Food Production Supervisor","Restaurant Supply Manager","Menu Quality Analyst",
    "Franchise Operations Coordinator","Retail Marketing Executive","Kitchen Systems Engineer",
    "Food Technology Specialist","Store Expansion Manager","Customer Service Trainer",
    "Procurement Officer","Distribution Planning Analyst","Operations Performance Manager",
    "Product Innovation Chef","Supply Forecasting Consultant","Restaurant Compliance Auditor",
    "Brand Strategy Executive","Inventory Audit Manager","Quality Control Engineer",
    "Retail Operations Specialist","Logistics Planning Supervisor"};
}

else if (companyName == "Domino's Pizza") {
    return new String[]{"Delivery Operations Manager","Pizza Production Specialist","Store Technology Engineer",
    "Supply Chain Supervisor","Menu Development Analyst","Customer Experience Lead",
    "Retail Franchise Manager","Inventory Systems Analyst","Kitchen Automation Developer",
    "Procurement Planner","Logistics Route Manager","Store Performance Analyst",
    "Digital Ordering Engineer","Brand Marketing Manager","Product Quality Inspector",
    "Food Innovation Consultant","Distribution Network Planner","Operations Improvement Lead",
    "Restaurant Expansion Specialist","Retail Data Analyst"};
}

else if (companyName == "FedEx") {
    return new String[]{"Logistics Operations Manager","Air Cargo Planner","Route Optimization Engineer",
    "Warehouse Automation Specialist","Supply Network Analyst","Fleet Operations Manager",
    "Parcel Sorting Engineer","Distribution Center Supervisor","Shipping Compliance Officer",
    "Transportation Systems Analyst","Delivery Performance Manager","Customs Clearance Specialist",
    "Cargo Tracking Engineer","International Logistics Consultant","Warehouse Safety Officer",
    "Freight Pricing Analyst","Delivery Scheduling Coordinator","Supply Forecast Manager",
    "Global Transport Strategist","Operations Risk Analyst"};
}

else if (companyName == "UPS") {
    return new String[]{"Package Distribution Manager","Fleet Maintenance Engineer","Route Efficiency Analyst",
    "Air Freight Coordinator","Warehouse Planning Engineer","Logistics Strategy Consultant",
    "Parcel Tracking Specialist","Delivery Optimization Analyst","Shipping Operations Lead",
    "International Trade Specialist","Freight Billing Analyst","Transport Compliance Officer",
    "Distribution Systems Architect","Operations Analytics Engineer","Ground Transport Planner",
    "Customer Logistics Manager","Cargo Safety Supervisor","Supply Chain Risk Analyst",
    "Parcel Automation Engineer","Network Planning Executive"};
}

else if (companyName == "DHL") {
    return new String[]{"Global Freight Manager","Customs Brokerage Specialist","Warehouse Network Planner",
    "International Shipping Analyst","Express Delivery Coordinator","Cargo Operations Engineer",
    "Supply Logistics Specialist","Air Freight Systems Analyst","Transport Optimization Consultant",
    "Parcel Tracking Developer","Freight Forwarding Specialist","Operations Control Manager",
    "Distribution Planning Engineer","Supply Chain Consultant","Delivery Performance Analyst",
    "Global Logistics Auditor","Inventory Movement Analyst","Freight Systems Architect",
    "Shipping Compliance Manager","Operations Analytics Specialist"};
}

else if (companyName == "AirAsia") {
    return new String[]{"Flight Dispatch Manager","Ground Operations Supervisor","Revenue Management Analyst",
    "Aviation Scheduling Specialist","Aircraft Turnaround Coordinator","Airline Network Planner",
    "Cabin Services Manager","Flight Data Analyst","Airport Operations Engineer",
    "Ticketing Systems Analyst","Cargo Operations Planner","Fleet Utilization Analyst",
    "Aviation Compliance Officer","Route Development Manager","Passenger Services Executive",
    "Aviation Safety Specialist","Maintenance Planning Engineer","Airline IT Systems Analyst",
    "Airport Security Manager","Flight Performance Engineer"};
}
else if (companyName == "Costco") {
    return new String[]{"Warehouse Operations Manager","Bulk Procurement Specialist","Inventory Flow Analyst",
    "Membership Services Executive","Retail Pricing Analyst","Distribution Center Planner",
    "Cold Storage Supervisor","Supply Forecasting Analyst","Store Layout Designer",
    "Logistics Network Engineer","Vendor Coordination Manager","Retail Compliance Officer",
    "Product Sampling Coordinator","E-commerce Fulfillment Analyst","Wholesale Marketing Manager",
    "Store Technology Specialist","Inventory Audit Supervisor","Category Buying Executive",
    "Customer Loyalty Analyst","Operations Efficiency Manager"};
}

else if (companyName == "IKEA") {
    return new String[]{"Furniture Design Engineer","Store Planning Specialist","Supply Chain Designer",
    "Flat-Pack Packaging Engineer","Retail Space Architect","Customer Experience Manager",
    "Product Assembly Specialist","Global Sourcing Manager","Sustainability Designer",
    "Home Furnishing Consultant","Warehouse Logistics Engineer","Product Development Analyst",
    "Inventory Optimization Planner","Retail Sales Strategist","Showroom Coordinator",
    "Interior Design Advisor","Distribution Network Analyst","Store Operations Engineer",
    "Retail Expansion Consultant","Product Quality Auditor"};
}

else if (companyName == "Starbucks") {
    return new String[]{"Beverage Innovation Specialist","Store Operations Manager","Coffee Roasting Expert",
    "Supply Chain Coordinator","Retail Experience Designer","Customer Loyalty Manager",
    "Store Development Planner","Food Safety Officer","Barista Training Manager",
    "Product Sourcing Analyst","Global Brand Strategist","Distribution Center Supervisor",
    "Menu Development Consultant","Quality Assurance Auditor","Retail Performance Analyst",
    "Digital Ordering Specialist","Store Marketing Executive","Inventory Control Manager",
    "Procurement Specialist","Operations Excellence Lead"};
}

else if (companyName == "McDonald's") {
    return new String[]{"Restaurant Operations Manager","Food Safety Inspector","Franchise Development Officer",
    "Supply Network Planner","Menu Innovation Analyst","Quick Service Training Manager",
    "Kitchen Automation Specialist","Customer Service Executive","Drive-Thru Operations Manager",
    "Procurement Logistics Analyst","Global Sourcing Consultant","Retail Expansion Planner",
    "Brand Communications Manager","Restaurant Performance Analyst","Distribution Supervisor",
    "Product Quality Specialist","Marketing Campaign Executive","Franchise Compliance Auditor",
    "Operations Strategy Analyst","Inventory Systems Engineer"};
}

else if (companyName == "KFC") {
    return new String[]{"Food Production Supervisor","Restaurant Supply Manager","Menu Quality Analyst",
    "Franchise Operations Coordinator","Retail Marketing Executive","Kitchen Systems Engineer",
    "Food Technology Specialist","Store Expansion Manager","Customer Service Trainer",
    "Procurement Officer","Distribution Planning Analyst","Operations Performance Manager",
    "Product Innovation Chef","Supply Forecasting Consultant","Restaurant Compliance Auditor",
    "Brand Strategy Executive","Inventory Audit Manager","Quality Control Engineer",
    "Retail Operations Specialist","Logistics Planning Supervisor"};
}

else if (companyName == "Domino's Pizza") {
    return new String[]{"Delivery Operations Manager","Pizza Production Specialist","Store Technology Engineer",
    "Supply Chain Supervisor","Menu Development Analyst","Customer Experience Lead",
    "Retail Franchise Manager","Inventory Systems Analyst","Kitchen Automation Developer",
    "Procurement Planner","Logistics Route Manager","Store Performance Analyst",
    "Digital Ordering Engineer","Brand Marketing Manager","Product Quality Inspector",
    "Food Innovation Consultant","Distribution Network Planner","Operations Improvement Lead",
    "Restaurant Expansion Specialist","Retail Data Analyst"};
}

else if (companyName == "FedEx") {
    return new String[]{"Logistics Operations Manager","Air Cargo Planner","Route Optimization Engineer",
    "Warehouse Automation Specialist","Supply Network Analyst","Fleet Operations Manager",
    "Parcel Sorting Engineer","Distribution Center Supervisor","Shipping Compliance Officer",
    "Transportation Systems Analyst","Delivery Performance Manager","Customs Clearance Specialist",
    "Cargo Tracking Engineer","International Logistics Consultant","Warehouse Safety Officer",
    "Freight Pricing Analyst","Delivery Scheduling Coordinator","Supply Forecast Manager",
    "Global Transport Strategist","Operations Risk Analyst"};
}

else if (companyName == "UPS") {
    return new String[]{"Package Distribution Manager","Fleet Maintenance Engineer","Route Efficiency Analyst",
    "Air Freight Coordinator","Warehouse Planning Engineer","Logistics Strategy Consultant",
    "Parcel Tracking Specialist","Delivery Optimization Analyst","Shipping Operations Lead",
    "International Trade Specialist","Freight Billing Analyst","Transport Compliance Officer",
    "Distribution Systems Architect","Operations Analytics Engineer","Ground Transport Planner",
    "Customer Logistics Manager","Cargo Safety Supervisor","Supply Chain Risk Analyst",
    "Parcel Automation Engineer","Network Planning Executive"};
}

else if (companyName == "DHL") {
    return new String[]{"Global Freight Manager","Customs Brokerage Specialist","Warehouse Network Planner",
    "International Shipping Analyst","Express Delivery Coordinator","Cargo Operations Engineer",
    "Supply Logistics Specialist","Air Freight Systems Analyst","Transport Optimization Consultant",
    "Parcel Tracking Developer","Freight Forwarding Specialist","Operations Control Manager",
    "Distribution Planning Engineer","Supply Chain Consultant","Delivery Performance Analyst",
    "Global Logistics Auditor","Inventory Movement Analyst","Freight Systems Architect",
    "Shipping Compliance Manager","Operations Analytics Specialist"};
}

else if (companyName == "AirAsia") {
    return new String[]{"Flight Dispatch Manager","Ground Operations Supervisor","Revenue Management Analyst",
    "Aviation Scheduling Specialist","Aircraft Turnaround Coordinator","Airline Network Planner",
    "Cabin Services Manager","Flight Data Analyst","Airport Operations Engineer",
    "Ticketing Systems Analyst","Cargo Operations Planner","Fleet Utilization Analyst",
    "Aviation Compliance Officer","Route Development Manager","Passenger Services Executive",
    "Aviation Safety Specialist","Maintenance Planning Engineer","Airline IT Systems Analyst",
    "Airport Security Manager","Flight Performance Engineer"};
}
else if (companyName == "Samsung") {
    return new String[]{"Mobile Hardware Engineer","Semiconductor Fabrication Specialist","Display Technology Engineer",
    "Consumer Electronics Designer","Chipset Validation Engineer","5G Network Engineer",
    "Embedded Systems Developer","Appliance Systems Engineer","Memory Architecture Specialist",
    "Device Testing Engineer","Product Certification Manager","IoT Platform Engineer",
    "Firmware Optimization Engineer","Electronics Reliability Analyst","Smart TV Software Engineer",
    "Manufacturing Process Planner","Component Sourcing Specialist","Battery Technology Engineer",
    "Device Security Engineer","R&D Innovation Manager"};
}

else if (companyName == "Sony") {
    return new String[]{"Game Console Engineer","Audio Hardware Designer","Imaging Systems Engineer",
    "PlayStation Developer","Consumer Electronics Analyst","Camera Firmware Engineer",
    "Media Production Technologist","Entertainment Licensing Manager","Visual Effects Engineer",
    "Music Streaming Engineer","VR Systems Developer","Electronics Testing Specialist",
    "Content Distribution Manager","Broadcast Technology Engineer","Digital Imaging Scientist",
    "Product Innovation Designer","Hardware Validation Analyst","Creative Media Engineer",
    "Home Entertainment Architect","Sound Engineering Specialist"};
}

else if (companyName == "Panasonic") {
    return new String[]{"Home Appliance Engineer","Energy Storage Engineer","Industrial Automation Specialist",
    "Consumer Device Designer","Battery Systems Architect","HVAC Systems Engineer",
    "Electronic Components Analyst","Factory Automation Engineer","Embedded Controller Developer",
    "Renewable Energy Consultant","Power Solutions Engineer","Manufacturing Quality Analyst",
    "Appliance Software Developer","Industrial IoT Engineer","Smart Living Designer",
    "Product Reliability Engineer","Supply Network Planner","Electronics Compliance Officer",
    "Innovation Research Engineer","Product Lifecycle Analyst"};
}

else if (companyName == "Xiaomi") {
    return new String[]{"Smartphone UI Developer","IoT Ecosystem Engineer","Consumer Electronics Analyst",
    "Mobile Camera Engineer","Firmware Integration Specialist","Smart Device Designer",
    "Mobile Performance Engineer","Device Optimization Analyst","Cloud Sync Engineer",
    "Wearable Technology Developer","Hardware Testing Specialist","Battery Efficiency Engineer",
    "Retail Product Strategist","Smart Home Integration Engineer","E-commerce Tech Analyst",
    "Component Procurement Specialist","Android Systems Engineer","Device UX Designer",
    "Telecom Certification Engineer","Product Support Analyst"};
}

else if (companyName == "Lenovo") {
    return new String[]{"Laptop Hardware Engineer","Enterprise Computing Specialist","Server Infrastructure Engineer",
    "PC Performance Analyst","Cloud Device Manager","ThinkPad Systems Designer",
    "Device Security Architect","Workstation Validation Engineer","IT Asset Engineer",
    "Firmware Development Engineer","Hardware Testing Manager","Global Support Specialist",
    "Component Quality Analyst","Embedded BIOS Developer","Product Deployment Manager",
    "IT Infrastructure Consultant","Supply Operations Analyst","Device Lifecycle Engineer",
    "Network Systems Planner","Product Reliability Specialist"};
}

else if (companyName == "AMD") {
    return new String[]{"CPU Microarchitecture Engineer","GPU Core Designer","Chip Verification Engineer",
    "Silicon Validation Specialist","Processor Performance Analyst","Graphics Driver Developer",
    "Hardware Debug Engineer","High-Speed Interface Engineer","Semiconductor Packaging Specialist",
    "FPGA Solutions Architect","Thermal Systems Engineer","Power Efficiency Analyst",
    "Hardware Simulation Engineer","Platform Enablement Specialist","Compute Systems Architect",
    "Data Center Chip Engineer","Memory Controller Developer","Embedded Processor Engineer",
    "Hardware Security Researcher","IC Testing Specialist"};
}

else if (companyName == "Qualcomm") {
    return new String[]{"Wireless Modem Engineer","5G Chipset Developer","RF Systems Engineer",
    "Mobile Processor Architect","Telecom Protocol Specialist","Signal Processing Engineer",
    "IoT Connectivity Engineer","Chipset Integration Specialist","Bluetooth Systems Engineer",
    "Wi-Fi Firmware Developer","Baseband Engineer","Mobile SoC Designer",
    "Semiconductor Systems Analyst","Embedded RF Developer","Network Optimization Engineer",
    "Hardware Validation Lead","Mobile Platform Engineer","Connectivity Solutions Architect",
    "Telecommunications Analyst","Silicon Debug Engineer"};
}

else if (companyName == "Hyundai") {
    return new String[]{"Electric Vehicle Engineer","Automotive Assembly Specialist","Battery Pack Designer",
    "Vehicle Infotainment Engineer","Mobility Systems Analyst","Manufacturing Robotics Engineer",
    "Autonomous Driving Developer","Quality Control Supervisor","Powertrain Integration Engineer",
    "Automotive Testing Specialist","Supply Logistics Planner","Emission Compliance Engineer",
    "Production Efficiency Analyst","EV Charging Systems Engineer","Vehicle Safety Engineer",
    "Chassis Development Specialist","Industrial Automation Manager","Smart Mobility Consultant",
    "Factory Process Engineer","Product Certification Specialist"};
}

else if (companyName == "Kia") {
    return new String[]{"Hybrid Vehicle Engineer","Automotive Design Analyst","Assembly Line Supervisor",
    "Vehicle Software Engineer","Battery Management Specialist","Mobility Platform Developer",
    "Car Electronics Engineer","Manufacturing Planner","Emission Testing Analyst",
    "Production Control Manager","Automotive Diagnostics Specialist","Quality Inspection Engineer",
    "Infotainment Systems Designer","Factory Automation Engineer","Vehicle Dynamics Engineer",
    "Supply Chain Coordinator","Automotive Safety Analyst","Component Sourcing Manager",
    "Automobile Innovation Engineer","After-Sales Support Manager"};
}

else if (companyName == "Ferrari") {
    return new String[]{"Supercar Design Engineer","Performance Tuning Specialist","Aerodynamics Researcher",
    "Racing Strategy Analyst","Engine Calibration Engineer","Chassis Development Engineer",
    "Motorsport Data Analyst","Carbon Fiber Specialist","Vehicle Simulation Engineer",
    "High-Performance Testing Engineer","Luxury Brand Strategist","Mechanical Systems Architect",
    "Track Performance Analyst","Automotive R&D Manager","Precision Manufacturing Engineer",
    "Vehicle Control Systems Developer","Racing Electronics Specialist","Performance Analytics Engineer",
    "Product Excellence Manager","Vehicle Innovation Consultant"};
}
else if (companyName == "Twitch") {
    return new String[]{"Live Streaming Engineer","Gaming Platform Developer","Streamer Support Manager",
    "Content Moderation Analyst","Real-Time Chat Engineer","Ad Monetization Specialist",
    "Video Encoding Engineer","Creator Partnership Manager","Audience Growth Analyst",
    "Platform Reliability Engineer","Community Engagement Lead","Streaming Infrastructure Architect",
    "Digital Media Strategist","Backend Streaming Developer","Gaming Analytics Engineer",
    "User Trust Specialist","Subscription Systems Engineer","Creator Success Manager",
    "Platform Security Analyst","Interactive Features Developer"};
}

else if (companyName == "Reddit") {
    return new String[]{"Community Platform Engineer","Subreddit Moderator Tools Developer",
    "Content Ranking Engineer","User Engagement Analyst","Ad Targeting Specialist",
    "Platform Scalability Engineer","Trust and Safety Analyst","Backend API Engineer",
    "Search Relevance Engineer","User Retention Strategist","Data Insights Analyst",
    "Mobile Community Developer","Content Policy Specialist","Growth Marketing Analyst",
    "Cloud Infrastructure Engineer","User Feedback Analyst","Spam Detection Engineer",
    "Community Operations Manager","Product Experimentation Engineer","Platform Analytics Manager"};
}

else if (companyName == "Intellicom") {
    return new String[]{"Telecom Infrastructure Engineer","Fiber Network Specialist",
    "5G Deployment Analyst","Network Security Engineer","Telecom Billing Analyst",
    "Radio Frequency Planner","Core Network Engineer","Telecom Operations Manager",
    "Signal Optimization Engineer","Telecom Systems Architect","Customer Network Specialist",
    "Telecom Compliance Officer","Switching Engineer","Mobile Network Analyst",
    "Transmission Systems Engineer","Network Monitoring Specialist","Telecom Data Analyst",
    "Spectrum Planning Engineer","Broadband Deployment Manager","Telecom Solutions Consultant"};
}

else if (companyName == "Airbnb India") {
    return new String[]{"Regional Host Manager","Travel Experience Analyst",
    "Localization Engineer","Marketplace Expansion Lead","Customer Trust Analyst",
    "Travel Data Insights Manager","Booking Systems Engineer","Hospitality Consultant",
    "Regional Marketing Strategist","Host Operations Specialist","Payment Settlement Analyst",
    "Fraud Prevention Specialist","User Experience Researcher","Travel Supply Planner",
    "Regional Support Executive","Compliance Monitoring Officer","Search Optimization Engineer",
    "Pricing Strategy Analyst","Travel Growth Manager","Platform Integration Engineer"};
}

else if (companyName == "Flipkart") {
    return new String[]{"Marketplace Operations Manager","Seller Support Specialist",
    "E-commerce Data Analyst","Warehouse Automation Engineer","Last Mile Delivery Planner",
    "Product Catalog Manager","Pricing Intelligence Analyst","Supply Chain Coordinator",
    "Customer Experience Analyst","Digital Merchandising Executive","Fraud Monitoring Analyst",
    "Payment Operations Engineer","Inventory Allocation Manager","Retail Analytics Specialist",
    "Fulfillment Optimization Engineer","Vendor Performance Analyst","Mobile App Developer",
    "Product Growth Analyst","Returns Management Specialist","Logistics Tech Engineer"};
}

else if (companyName == "Swiggy") {
    return new String[]{"Food Delivery Operations Manager","Restaurant Partner Manager",
    "Fleet Management Analyst","Delivery Route Optimizer","Order Management Engineer",
    "Hyperlocal Logistics Planner","Customer Support Executive","Kitchen Operations Analyst",
    "Real-Time Dispatch Engineer","Vendor Acquisition Specialist","Food Safety Auditor",
    "Marketplace Pricing Analyst","Delivery Performance Manager","Restaurant Analytics Specialist",
    "App Experience Designer","Growth Campaign Manager","Supply Forecast Analyst",
    "Onboarding Specialist","Partner Success Executive","Platform Data Engineer"};
}

else if (companyName == "Zomato") {
    return new String[]{"Restaurant Listings Manager","Food Content Curator",
    "Delivery Operations Lead","Dining Analytics Specialist","User Rating Analyst",
    "Partner Success Manager","Hyperlocal Marketing Executive","Menu Digitization Specialist",
    "Food Discovery Engineer","Order Allocation Analyst","Delivery Logistics Planner",
    "Restaurant Compliance Auditor","Customer Engagement Analyst","Growth Strategy Manager",
    "App Backend Developer","Food Review Moderator","Merchant Support Engineer",
    "Pricing Optimization Analyst","Operations Intelligence Manager","Platform Integration Specialist"};
}

else if (companyName == "Ola") {
    return new String[]{"Ride Allocation Engineer","Driver Onboarding Manager",
    "Mobility Pricing Analyst","Fleet Operations Executive","Location Intelligence Analyst",
    "Vehicle Compliance Officer","Dispatch Optimization Engineer","Driver Experience Manager",
    "Mobility Data Scientist","Route Mapping Specialist","Trip Monitoring Analyst",
    "Electric Fleet Planner","Customer Safety Manager","Ride Analytics Engineer",
    "Partner Acquisition Specialist","Demand Forecasting Manager","App Platform Engineer",
    "Fleet Maintenance Coordinator","Operations Strategy Lead","Payment Settlement Analyst"};
}

else if (companyName == "SpaceX India") {
    return new String[]{"Launch Integration Specialist","Satellite Deployment Engineer",
    "Space Systems Analyst","Rocket Assembly Engineer","Payload Validation Specialist",
    "Orbital Research Scientist","Space Logistics Manager","Telemetry Data Analyst",
    "Flight Readiness Engineer","Aerospace Manufacturing Specialist","Spacecraft Testing Analyst",
    "Ground Station Engineer","Mission Systems Planner","Space Simulation Engineer",
    "Propulsion Systems Analyst","Launch Safety Officer","Space Communications Specialist",
    "Rocket Systems Engineer","Aerospace Compliance Manager","Space Innovation Analyst"};
}

else if (companyName == "Spotify India") {
    return new String[]{"Music Licensing Manager","Audio Platform Engineer",
    "Regional Content Strategist","Music Analytics Specialist","Podcast Operations Manager",
    "Artist Relations Executive","User Personalization Engineer","Streaming Data Analyst",
    "Mobile Audio Developer","Ad Revenue Analyst","Sound Quality Engineer",
    "Digital Music Curator","Growth Marketing Manager","Backend Audio Engineer",
    "Music Trend Analyst","Subscription Systems Manager","Community Engagement Executive",
    "Content Delivery Engineer","Music Campaign Specialist","Platform Monetization Analyst"};
}
else if (companyName == "Twitch") {
    return new String[]{"Live Streaming Engineer","Gaming Platform Developer","Streamer Support Manager",
    "Content Moderation Analyst","Real-Time Chat Engineer","Ad Monetization Specialist",
    "Video Encoding Engineer","Creator Partnership Manager","Audience Growth Analyst",
    "Platform Reliability Engineer","Community Engagement Lead","Streaming Infrastructure Architect",
    "Digital Media Strategist","Backend Streaming Developer","Gaming Analytics Engineer",
    "User Trust Specialist","Subscription Systems Engineer","Creator Success Manager",
    "Platform Security Analyst","Interactive Features Developer"};
}

else if (companyName == "Reddit") {
    return new String[]{"Community Platform Engineer","Subreddit Moderator Tools Developer",
    "Content Ranking Engineer","User Engagement Analyst","Ad Targeting Specialist",
    "Platform Scalability Engineer","Trust and Safety Analyst","Backend API Engineer",
    "Search Relevance Engineer","User Retention Strategist","Data Insights Analyst",
    "Mobile Community Developer","Content Policy Specialist","Growth Marketing Analyst",
    "Cloud Infrastructure Engineer","User Feedback Analyst","Spam Detection Engineer",
    "Community Operations Manager","Product Experimentation Engineer","Platform Analytics Manager"};
}

else if (companyName == "Intellicom") {
    return new String[]{"Telecom Infrastructure Engineer","Fiber Network Specialist",
    "5G Deployment Analyst","Network Security Engineer","Telecom Billing Analyst",
    "Radio Frequency Planner","Core Network Engineer","Telecom Operations Manager",
    "Signal Optimization Engineer","Telecom Systems Architect","Customer Network Specialist",
    "Telecom Compliance Officer","Switching Engineer","Mobile Network Analyst",
    "Transmission Systems Engineer","Network Monitoring Specialist","Telecom Data Analyst",
    "Spectrum Planning Engineer","Broadband Deployment Manager","Telecom Solutions Consultant"};
}

else if (companyName == "Airbnb India") {
    return new String[]{"Regional Host Manager","Travel Experience Analyst",
    "Localization Engineer","Marketplace Expansion Lead","Customer Trust Analyst",
    "Travel Data Insights Manager","Booking Systems Engineer","Hospitality Consultant",
    "Regional Marketing Strategist","Host Operations Specialist","Payment Settlement Analyst",
    "Fraud Prevention Specialist","User Experience Researcher","Travel Supply Planner",
    "Regional Support Executive","Compliance Monitoring Officer","Search Optimization Engineer",
    "Pricing Strategy Analyst","Travel Growth Manager","Platform Integration Engineer"};
}

else if (companyName == "Flipkart") {
    return new String[]{"Marketplace Operations Manager","Seller Support Specialist",
    "E-commerce Data Analyst","Warehouse Automation Engineer","Last Mile Delivery Planner",
    "Product Catalog Manager","Pricing Intelligence Analyst","Supply Chain Coordinator",
    "Customer Experience Analyst","Digital Merchandising Executive","Fraud Monitoring Analyst",
    "Payment Operations Engineer","Inventory Allocation Manager","Retail Analytics Specialist",
    "Fulfillment Optimization Engineer","Vendor Performance Analyst","Mobile App Developer",
    "Product Growth Analyst","Returns Management Specialist","Logistics Tech Engineer"};
}

else if (companyName == "Swiggy") {
    return new String[]{"Food Delivery Operations Manager","Restaurant Partner Manager",
    "Fleet Management Analyst","Delivery Route Optimizer","Order Management Engineer",
    "Hyperlocal Logistics Planner","Customer Support Executive","Kitchen Operations Analyst",
    "Real-Time Dispatch Engineer","Vendor Acquisition Specialist","Food Safety Auditor",
    "Marketplace Pricing Analyst","Delivery Performance Manager","Restaurant Analytics Specialist",
    "App Experience Designer","Growth Campaign Manager","Supply Forecast Analyst",
    "Onboarding Specialist","Partner Success Executive","Platform Data Engineer"};
}

else if (companyName == "Zomato") {
    return new String[]{"Restaurant Listings Manager","Food Content Curator",
    "Delivery Operations Lead","Dining Analytics Specialist","User Rating Analyst",
    "Partner Success Manager","Hyperlocal Marketing Executive","Menu Digitization Specialist",
    "Food Discovery Engineer","Order Allocation Analyst","Delivery Logistics Planner",
    "Restaurant Compliance Auditor","Customer Engagement Analyst","Growth Strategy Manager",
    "App Backend Developer","Food Review Moderator","Merchant Support Engineer",
    "Pricing Optimization Analyst","Operations Intelligence Manager","Platform Integration Specialist"};
}

else if (companyName == "Ola") {
    return new String[]{"Ride Allocation Engineer","Driver Onboarding Manager",
    "Mobility Pricing Analyst","Fleet Operations Executive","Location Intelligence Analyst",
    "Vehicle Compliance Officer","Dispatch Optimization Engineer","Driver Experience Manager",
    "Mobility Data Scientist","Route Mapping Specialist","Trip Monitoring Analyst",
    "Electric Fleet Planner","Customer Safety Manager","Ride Analytics Engineer",
    "Partner Acquisition Specialist","Demand Forecasting Manager","App Platform Engineer",
    "Fleet Maintenance Coordinator","Operations Strategy Lead","Payment Settlement Analyst"};
}

else if (companyName == "SpaceX India") {
    return new String[]{"Launch Integration Specialist","Satellite Deployment Engineer",
    "Space Systems Analyst","Rocket Assembly Engineer","Payload Validation Specialist",
    "Orbital Research Scientist","Space Logistics Manager","Telemetry Data Analyst",
    "Flight Readiness Engineer","Aerospace Manufacturing Specialist","Spacecraft Testing Analyst",
    "Ground Station Engineer","Mission Systems Planner","Space Simulation Engineer",
    "Propulsion Systems Analyst","Launch Safety Officer","Space Communications Specialist",
    "Rocket Systems Engineer","Aerospace Compliance Manager","Space Innovation Analyst"};
}

else if (companyName == "Spotify India") {
    return new String[]{"Music Licensing Manager","Audio Platform Engineer",
    "Regional Content Strategist","Music Analytics Specialist","Podcast Operations Manager",
    "Artist Relations Executive","User Personalization Engineer","Streaming Data Analyst",
    "Mobile Audio Developer","Ad Revenue Analyst","Sound Quality Engineer",
    "Digital Music Curator","Growth Marketing Manager","Backend Audio Engineer",
    "Music Trend Analyst","Subscription Systems Manager","Community Engagement Executive",
    "Content Delivery Engineer","Music Campaign Specialist","Platform Monetization Analyst"};
}
else if (companyName == "HP Enterprise") {
    return new String[]{"Enterprise Cloud Architect","Hybrid IT Consultant","Data Fabric Engineer",
    "Enterprise Storage Analyst","GreenLake Solutions Engineer","IT Transformation Manager",
    "Edge Computing Specialist","Enterprise Security Strategist","Workload Migration Engineer",
    "IT Asset Optimization Analyst","Infrastructure Modernization Engineer","Enterprise Support Lead",
    "High Availability Systems Engineer","Private Cloud Designer","IT Governance Specialist",
    "Enterprise Automation Consultant","Server Virtualization Engineer","Business Continuity Planner",
    "Technology Advisory Manager","Enterprise Performance Analyst"};
}

else if (companyName == "Atlassian") {
    return new String[]{"Agile Tools Developer","Jira Platform Engineer","DevOps Workflow Architect",
    "Collaboration Software Analyst","Productivity Solutions Designer","Cloud Tools Engineer",
    "Issue Tracking Specialist","Confluence Systems Developer","Agile Delivery Consultant",
    "Team Productivity Analyst","Software Lifecycle Engineer","DevOps Integrations Engineer",
    "Project Tracking Analyst","Platform Reliability Specialist","Technical Documentation Engineer",
    "Marketplace Plugin Developer","Engineering Tools Analyst","Cloud Migration Consultant",
    "Team Collaboration Strategist","Enterprise Agile Coach"};
}

else if (companyName == "ServiceNow") {
    return new String[]{"IT Service Management Developer","Workflow Automation Architect",
    "Incident Management Specialist","Service Catalog Engineer","Platform Customization Developer",
    "Enterprise IT Consultant","Digital Workflow Analyst","Cloud IT Operations Engineer",
    "ITSM Process Designer","Automation Implementation Consultant","IT Governance Architect",
    "Service Portal Developer","Operational Intelligence Analyst","Platform Security Consultant",
    "Configuration Management Engineer","IT Asset Tracking Specialist","Service Delivery Manager",
    "Enterprise Automation Analyst","Business Rules Developer","IT Transformation Advisor"};
}

else if (companyName == "Snowflake") {
    return new String[]{"Cloud Data Warehouse Engineer","Data Lake Architect",
    "Analytics Platform Specialist","SQL Optimization Engineer","Cloud ETL Developer",
    "Data Sharing Consultant","Warehouse Performance Analyst","Data Governance Specialist",
    "Cloud Migration Engineer","Data Modeling Architect","BI Integration Engineer",
    "Data Replication Specialist","Query Performance Analyst","Secure Data Engineer",
    "Cloud Data Strategist","Enterprise Data Consultant","Data Operations Engineer",
    "Data Pipeline Architect","Analytics Reliability Engineer","Cloud Storage Analyst"};
}

else if (companyName == "Databricks") {
    return new String[]{"Lakehouse Architect","Big Data Platform Engineer",
    "Spark Optimization Specialist","ML Platform Engineer","Data Science Consultant",
    "Streaming Data Engineer","AI Pipeline Developer","Distributed Data Engineer",
    "Analytics Infrastructure Engineer","Machine Learning Operations Specialist",
    "Data Governance Consultant","ETL Performance Engineer","Cloud Analytics Architect",
    "Real-Time Processing Engineer","ML Deployment Specialist","Data Transformation Engineer",
    "AI Model Validation Analyst","Cloud Data Strategist","Data Security Engineer",
    "Analytics Solutions Consultant"};
}

else if (companyName == "Unity") {
    return new String[]{"Game Engine Developer","3D Rendering Engineer",
    "Physics Simulation Specialist","VR Platform Developer","Mobile Game Architect",
    "Shader Programming Engineer","Game Monetization Analyst","Interactive Media Developer",
    "AR Content Engineer","Multiplayer Networking Engineer","Game Tools Specialist",
    "Performance Optimization Engineer","Game UI Designer","Real-Time Graphics Engineer",
    "Game QA Specialist","Asset Pipeline Engineer","Platform Porting Engineer",
    "Creative Game Designer","Game Analytics Specialist","Rendering Pipeline Architect"};
}

else if (companyName == "Epic Games") {
    return new String[]{"Unreal Engine Developer","Game Physics Engineer",
    "Level Design Specialist","Game AI Developer","Rendering Optimization Engineer",
    "Multiplayer Backend Developer","Game Economy Analyst","Interactive Systems Designer",
    "Game Animation Engineer","Cloud Gaming Engineer","Player Engagement Analyst",
    "Digital Content Engineer","Esports Platform Manager","Game Testing Lead",
    "Character Systems Developer","Virtual World Architect","Game Security Specialist",
    "Creative Technology Engineer","Game Monetization Strategist","Online Services Engineer"};
}

else if (companyName == "Square") {
    return new String[]{"Point of Sale Engineer","Merchant Services Specialist",
    "Payment Terminal Developer","Retail Analytics Engineer","Checkout Systems Designer",
    "FinTech Integration Consultant","Digital Receipt Platform Engineer","Transaction Insights Analyst",
    "Inventory POS Specialist","Mobile Payment Engineer","Retail Data Strategist",
    "Merchant Risk Analyst","Subscription Billing Developer","POS Security Specialist",
    "Retail Platform Architect","Payment Systems Analyst","Small Business Consultant",
    "Checkout UX Designer","Commerce Infrastructure Engineer","Merchant Operations Manager"};
}

else if (companyName == "Nokia") {
    return new String[]{"Telecom Equipment Engineer","Network Infrastructure Architect",
    "Fiber Deployment Specialist","5G Core Engineer","Telecommunications Analyst",
    "Network Optimization Engineer","Radio Systems Developer","Mobile Infrastructure Specialist",
    "Network Operations Consultant","Switching Systems Engineer","Broadband Architect",
    "Telecom Cloud Engineer","Signal Processing Analyst","Infrastructure Security Specialist",
    "Core Network Planner","Wireless Systems Architect","Telecom Performance Analyst",
    "Network Protocol Engineer","Digital Infrastructure Consultant","Telecom Integration Engineer"};
}

else if (companyName == "Ericsson") {
    return new String[]{"Radio Access Network Engineer","Telecom Deployment Specialist",
    "5G Rollout Engineer","Core Network Architect","Telecom Analytics Specialist",
    "Network Testing Engineer","Cloud RAN Developer","Telecom Field Engineer",
    "Network Integration Specialist","Signal Coverage Analyst","Telecom Strategy Consultant",
    "Network Reliability Engineer","Infrastructure Planning Analyst","Wireless Systems Developer",
    "Telecom Automation Engineer","Network Monitoring Specialist","Digital Infrastructure Architect",
    "Carrier Solutions Engineer","Telecom Compliance Specialist","Network Evolution Consultant"};
}

else if (companyName == "Bosch") {
    return new String[]{"Automotive Electronics Engineer","Industrial Control Specialist",
    "Embedded Systems Designer","Manufacturing Systems Engineer","Smart Mobility Developer",
    "Sensor Technology Specialist","Automation Testing Engineer","IoT Solutions Architect",
    "Mechanical Systems Engineer","Factory Robotics Specialist","Energy Systems Engineer",
    "Product Engineering Analyst","Industrial Safety Officer","Process Optimization Engineer",
    "Smart Factory Consultant","Supply Chain Engineering Specialist","Hardware Validation Engineer",
    "AIoT Platform Developer","Technical Operations Manager","Engineering Innovation Specialist"};
}

else if (companyName == "3M") {
    return new String[]{"Material Science Engineer","Adhesives Research Specialist",
    "Product Innovation Scientist","Industrial Solutions Consultant","Polymer Research Analyst",
    "Manufacturing Process Engineer","Quality Systems Specialist","Packaging Innovation Engineer",
    "Laboratory Testing Engineer","Safety Products Designer","Chemical Formulation Engineer",
    "Industrial Applications Analyst","R&D Program Manager","Product Testing Specialist",
    "Materials Development Engineer","Manufacturing Safety Officer","Product Certification Analyst",
    "Supply Chain Engineer","Research Laboratory Manager","Innovation Strategy Consultant"};
}

else if (companyName == "Siemens Healthineers") {
    return new String[]{"Medical Imaging Specialist","Diagnostic Systems Engineer",
    "Radiology Equipment Developer","Healthcare Solutions Architect","Clinical Integration Specialist",
    "Imaging Software Engineer","Patient Monitoring Engineer","Biomedical Systems Designer",
    "Medical Device Compliance Officer","Hospital Workflow Consultant","Digital Health Analyst",
    "Diagnostic Testing Engineer","Healthcare Data Architect","Medical Equipment QA Engineer",
    "Clinical Systems Analyst","Radiology Product Manager","Healthcare Innovation Engineer",
    "Imaging Platform Developer","Medical Technology Consultant","Biomedical Research Specialist"};
}

else if (companyName == "General Electric") {
    return new String[]{"Industrial Turbine Engineer","Power Generation Specialist",
    "Aviation Systems Engineer","Grid Infrastructure Analyst","Energy Operations Manager",
    "Industrial Automation Consultant","Renewable Energy Engineer","Gas Turbine Specialist",
    "Manufacturing Engineering Manager","Power Plant Analyst","Mechanical Systems Architect",
    "Industrial Data Engineer","Energy Storage Consultant","Aviation Maintenance Engineer",
    "Grid Reliability Specialist","Industrial IoT Engineer","Energy Efficiency Analyst",
    "Heavy Equipment Designer","Operational Excellence Engineer","Power Systems Strategist"};
}

else if (companyName == "Honeywell") {
    return new String[]{"Aerospace Control Engineer","Building Automation Specialist",
    "Industrial Safety Engineer","Smart Thermostat Developer","Defense Systems Analyst",
    "Process Control Architect","Energy Optimization Engineer","Industrial Cybersecurity Specialist",
    "Embedded Control Developer","Aviation Electronics Engineer","Fire Safety Systems Designer",
    "Automation Commissioning Engineer","Mechanical Controls Engineer","Industrial Solutions Consultant",
    "Operational Risk Engineer","IoT Security Analyst","Smart Infrastructure Planner",
    "Control Systems Integrator","Aerospace Software Engineer","Systems Engineering Manager"};
}
else if (companyName == "Rolls-Royce") {
    return new String[]{"Aero Engine Designer","Jet Propulsion Engineer","Turbine Blade Specialist",
    "Aviation Power Systems Analyst","Engine Performance Engineer","Aircraft Propulsion Tester",
    "Mechanical Dynamics Engineer","Aerospace Materials Scientist","Engine Assembly Planner",
    "Flight Certification Engineer","Marine Engine Specialist","Defense Propulsion Consultant",
    "Thermal Systems Engineer","Engine Diagnostics Analyst","Advanced Manufacturing Engineer",
    "Quality Assurance Inspector","Precision Machining Specialist","Aerospace R&D Engineer",
    "Reliability Testing Engineer","Aviation Systems Strategist"};
}

else if (companyName == "Blue Origin") {
    return new String[]{"Reusable Rocket Engineer","Launch Vehicle Designer","Orbital Systems Engineer",
    "Space Habitat Architect","Propellant Systems Analyst","Launch Operations Planner",
    "Aerospace Structures Engineer","Avionics Integration Engineer","Mission Flight Engineer",
    "Ground Systems Specialist","Spacecraft Thermal Engineer","Flight Simulation Analyst",
    "Rocket Test Engineer","Payload Integration Manager","Space Safety Officer",
    "Manufacturing Quality Engineer","Space Communications Analyst","Orbital Research Specialist",
    "Aerospace Production Planner","Launch Readiness Coordinator"};
}

else if (companyName == "Virgin Galactic") {
    return new String[]{"Space Tourism Engineer","Suborbital Flight Specialist","Passenger Safety Analyst",
    "Aerospace Cabin Designer","Flight Systems Architect","Rocket Plane Engineer",
    "Propulsion Research Analyst","Astronaut Training Coordinator","Flight Data Engineer",
    "Aerospace Integration Manager","Spacecraft Testing Engineer","Thermal Protection Specialist",
    "Space Operations Planner","Launch Pad Technician","Avionics Software Engineer",
    "Mission Control Analyst","Safety Certification Officer","Aerospace Manufacturing Lead",
    "Spacecraft Performance Engineer","Orbital Experience Consultant"};
}

else if (companyName == "Lufthansa") {
    return new String[]{"International Flight Planner","Aviation Fleet Analyst","Cabin Operations Manager",
    "Aircraft Maintenance Supervisor","Airline Revenue Strategist","Flight Safety Officer",
    "Aviation Scheduling Engineer","Cargo Operations Executive","Airport Coordination Manager",
    "Crew Training Specialist","Passenger Services Director","Aviation Compliance Auditor",
    "Air Traffic Liaison Manager","Maintenance Systems Engineer","Route Optimization Analyst",
    "Airline IT Support Specialist","Airport Logistics Planner","Flight Dispatch Analyst",
    "Aviation Quality Manager","Fleet Performance Engineer"};
}

else if (companyName == "Qatar Airways") {
    return new String[]{"Global Route Planner","Cabin Experience Designer","Airline Marketing Analyst",
    "Fleet Operations Engineer","Flight Scheduling Director","Passenger Journey Analyst",
    "Aviation Logistics Supervisor","Ground Handling Manager","Aviation Safety Trainer",
    "Airline Revenue Analyst","Cargo Network Planner","Aircraft Engineering Specialist",
    "Airport Services Consultant","Crew Operations Analyst","Flight Performance Supervisor",
    "Aviation Systems Engineer","International Compliance Officer","Fleet Utilization Manager",
    "Airport Infrastructure Analyst","Airline Digital Strategy Manager"};
}

else if (companyName == "American Airlines") {
    return new String[]{"Domestic Route Manager","Aircraft Dispatch Coordinator","Airport Operations Analyst",
    "Flight Crew Scheduler","Airline Customer Experience Manager","Fleet Maintenance Engineer",
    "Aviation Procurement Officer","Flight Operations Supervisor","Ticketing Systems Specialist",
    "Aviation IT Manager","Cargo Operations Analyst","Ground Services Coordinator",
    "Airline Data Analyst","Aircraft Reliability Engineer","Airport Planning Consultant",
    "Passenger Services Analyst","Crew Training Executive","Aviation Risk Manager",
    "Maintenance Planning Engineer","Flight Scheduling Specialist"};
}

else if (companyName == "Delta Airlines") {
    return new String[]{"Flight Network Planner","Aviation Customer Relations Manager","Aircraft Engineering Analyst",
    "Airline Operations Strategist","Airport Services Executive","Flight Data Scientist",
    "Cabin Services Coordinator","Fleet Logistics Manager","Ground Support Engineer",
    "Aviation Systems Architect","Safety Compliance Officer","Passenger Journey Designer",
    "Airline Revenue Planner","Aircraft Systems Inspector","Route Expansion Consultant",
    "Flight Readiness Engineer","Airline Procurement Analyst","Airport Technology Specialist",
    "Maintenance Control Manager","Aviation Analytics Lead"};
}

else if (companyName == "Pfizer India") {
    return new String[]{"Clinical Pharmacologist","Medical Trials Coordinator","Pharma Supply Manager",
    "Drug Formulation Analyst","Pharmaceutical Quality Officer","Biotech Process Engineer",
    "Healthcare Regulatory Specialist","Pharma Distribution Planner","Medical Data Researcher",
    "Pharmacovigilance Manager","Lab Operations Supervisor","Drug Manufacturing Engineer",
    "Medical Affairs Specialist","Quality Validation Engineer","Therapeutic Research Analyst",
    "Biopharma Innovation Manager","Clinical Documentation Analyst","Pharma Compliance Auditor",
    "Production Technology Engineer","Medical Strategy Consultant"};
}

else if (companyName == "Moderna") {
    return new String[]{"mRNA Research Scientist","Vaccine Development Engineer","Immunology Specialist",
    "Clinical Data Analyst","Biotech Manufacturing Engineer","Pharma Innovation Consultant",
    "Molecular Biology Researcher","Quality Systems Manager","Lab Automation Engineer",
    "Drug Stability Analyst","Therapeutics Development Lead","Regulatory Affairs Consultant",
    "Vaccine Safety Officer","Bioprocess Optimization Engineer","Healthcare Research Analyst",
    "Pharma Logistics Planner","Biotech Validation Engineer","Medical Trials Engineer",
    "Genetic Research Specialist","Clinical Strategy Advisor"};
}

else if (companyName == "AstraZeneca") {
    return new String[]{"Oncology Research Scientist","Clinical Trial Manager","Biotech Product Engineer",
    "Pharmaceutical Supply Analyst","Medical Compliance Specialist","Drug Discovery Researcher",
    "Healthcare Innovation Analyst","Therapeutics Program Manager","Quality Assurance Pharmacist",
    "Clinical Monitoring Officer","Pharma Systems Engineer","Drug Manufacturing Analyst",
    "Medical Product Designer","Clinical Research Associate","Regulatory Compliance Analyst",
    "Pharma Operations Manager","Healthcare Safety Consultant","Biotech Process Developer",
    "Medical Affairs Manager","Clinical Strategy Engineer"};
}

else if (companyName == "Siemens Energy") {
    return new String[]{"Power Grid Engineer","Renewable Systems Architect","Wind Turbine Specialist",
    "Energy Storage Consultant","Thermal Plant Engineer","Gas Turbine Analyst",
    "Smart Grid Developer","Energy Infrastructure Planner","Hydrogen Systems Engineer",
    "Power Distribution Specialist","Energy Forecast Analyst","Electrical Protection Engineer",
    "Industrial Energy Auditor","Grid Stability Engineer","Power Systems Researcher",
    "Sustainable Energy Consultant","Control Room Engineer","Plant Operations Analyst",
    "Energy Efficiency Engineer","Grid Modernization Specialist"};
}

else if (companyName == "ABB") {
    return new String[]{"Industrial Robotics Engineer","Power Automation Specialist","Factory Electrification Engineer",
    "Motion Control Developer","Smart Manufacturing Analyst","Process Automation Architect",
    "Industrial IoT Specialist","Electrical Systems Designer","Grid Integration Engineer",
    "Energy Distribution Analyst","Control Panel Engineer","Plant Optimization Consultant",
    "Power Electronics Engineer","Automation Testing Specialist","Industrial Software Developer",
    "Electrical Safety Engineer","Digital Substation Architect","Motor Systems Specialist",
    "Automation Project Manager","Industrial Systems Strategist"};
}

else if (companyName == "Tesla Energy") {
    return new String[]{"Solar Systems Engineer","Battery Storage Architect","EV Charging Infrastructure Engineer",
    "Energy Analytics Specialist","Grid Storage Engineer","Renewable Project Planner",
    "Power Conversion Engineer","Energy Optimization Analyst","Sustainable Systems Designer",
    "Smart Charging Consultant","Energy Network Planner","Battery Performance Engineer",
    "Microgrid Architect","Energy Deployment Specialist","Grid Services Analyst",
    "Clean Energy Strategist","Power Electronics Designer","Energy Product Manager",
    "Solar Installation Engineer","Renewable Systems Consultant"};
}

else if (companyName == "Space Research Organization") {
    return new String[]{"Satellite Systems Engineer","Launch Vehicle Analyst","Orbital Mechanics Researcher",
    "Payload Development Specialist","Space Navigation Engineer","Aerospace Telemetry Analyst",
    "Spacecraft Assembly Engineer","Propulsion Testing Engineer","Deep Space Communications Engineer",
    "Rocket Fuel Chemist","Space Mission Planner","Astrophysics Data Analyst",
    "Launch Operations Engineer","Aerospace Quality Specialist","Flight Control Analyst",
    "Space Materials Scientist","Spacecraft Integration Engineer","Space Safety Officer",
    "Mission Simulation Engineer","Aerospace Systems Consultant"};
}

else if (companyName == "Lockheed Space") {
    return new String[]{"Satellite Payload Engineer","Space Defense Systems Analyst","Orbital Control Engineer",
    "Spacecraft Thermal Analyst","Rocket Systems Architect","Defense Space Planner",
    "Space Radar Specialist","Space Security Engineer","Launch Integration Manager",
    "Space Mission Designer","Aerospace Electronics Engineer","Satellite Communications Analyst",
    "Deep Space Engineer","Orbital Research Analyst","Spacecraft Reliability Engineer",
    "Launch Systems Engineer","Defense Aerospace Consultant","Satellite Testing Specialist",
    "Space Operations Engineer","Mission Readiness Officer"};
}
else if (companyName == "Hyatt") {
    return new String[]{"Hotel Operations Manager","Guest Experience Director","Hospitality Revenue Analyst",
    "Luxury Brand Strategist","Hotel IT Systems Manager","Front Office Supervisor",
    "Food and Beverage Planner","Event Coordination Manager","Room Inventory Analyst",
    "Hospitality Marketing Lead","Housekeeping Operations Analyst","Resort Facilities Manager",
    "Customer Loyalty Strategist","Travel Partnerships Manager","Hospitality Compliance Officer",
    "Hotel Procurement Specialist","Concierge Services Manager","Hospitality Data Analyst",
    "Resort Expansion Planner","Guest Relations Executive"};
}

else if (companyName == "Marriott") {
    return new String[]{"Global Hospitality Manager","Resort Operations Planner","Hotel Technology Architect",
    "Event Experience Designer","Hotel Revenue Strategist","Property Management Analyst",
    "Guest Services Coordinator","Travel Experience Analyst","Hospitality Procurement Lead",
    "Brand Portfolio Manager","Hotel Safety Officer","Room Services Supervisor",
    "Resort Logistics Planner","Customer Engagement Specialist","Hospitality Quality Auditor",
    "Luxury Property Consultant","Hotel Expansion Strategist","Front Desk Operations Lead",
    "Hospitality IT Engineer","Resort Analytics Manager"};
}

else if (companyName == "Hilton") {
    return new String[]{"Hotel Development Manager","Luxury Resort Analyst","Hospitality Strategy Consultant",
    "Property Operations Engineer","Travel Services Coordinator","Hotel Finance Analyst",
    "Guest Loyalty Manager","Conference Services Director","Room Management Specialist",
    "Hospitality Compliance Analyst","Hotel Marketing Executive","Resort Experience Planner",
    "Front Office Analyst","Hotel Technology Specialist","Travel Operations Consultant",
    "Catering Services Manager","Guest Relations Analyst","Hospitality Innovation Lead",
    "Hotel Procurement Analyst","Resort Operations Strategist"};
}

else if (companyName == "Air France") {
    return new String[]{"Flight Network Strategist","Aircraft Fleet Analyst","Airline Services Manager",
    "Aviation Maintenance Planner","Passenger Experience Consultant","Flight Operations Analyst",
    "Airport Ground Coordinator","Aviation Data Engineer","Crew Performance Manager",
    "Airline Revenue Optimization Analyst","Flight Safety Specialist","Airport Infrastructure Planner",
    "Aviation Compliance Engineer","Route Development Manager","Flight Scheduling Engineer",
    "Aviation Customer Support Lead","Airline Logistics Analyst","Fleet Performance Specialist",
    "Aircraft Systems Consultant","International Aviation Planner"};
}

else if (companyName == "Embraer") {
    return new String[]{"Regional Jet Engineer","Aircraft Cabin Designer","Avionics Testing Engineer",
    "Flight Systems Architect","Aerospace Integration Specialist","Jet Performance Analyst",
    "Aircraft Production Planner","Aviation Research Engineer","Flight Certification Analyst",
    "Aircraft Systems Developer","Propulsion Optimization Engineer","Aerospace Materials Analyst",
    "Manufacturing Quality Planner","Flight Dynamics Engineer","Aviation Systems Strategist",
    "Jet Maintenance Specialist","Aircraft Design Consultant","Aerospace Innovation Manager",
    "Flight Test Coordinator","Jet Reliability Engineer"};
}

else if (companyName == "Bombardier") {
    return new String[]{"Business Jet Designer","Rail Systems Engineer","Aircraft Assembly Manager",
    "Transportation Systems Analyst","Aerospace Control Engineer","Train Signaling Specialist",
    "Rail Infrastructure Planner","Jet Cabin Systems Engineer","Flight Testing Analyst",
    "Rolling Stock Engineer","Transit Operations Consultant","Jet Performance Analyst",
    "Rail Electrification Specialist","Aerospace Safety Engineer","Transportation Innovation Lead",
    "Manufacturing Planner","Rail Systems Architect","Aircraft Structural Analyst",
    "Transit Network Strategist","Rail Maintenance Supervisor"};
}

else if (companyName == "Accor") {
    return new String[]{"Hospitality Brand Manager","Hotel Network Planner","Guest Experience Strategist",
    "Property Development Analyst","Luxury Travel Consultant","Hospitality Systems Engineer",
    "Resort Operations Director","Travel Loyalty Manager","Hotel Technology Planner",
    "Event Hospitality Manager","Room Revenue Specialist","Hotel Expansion Analyst",
    "Customer Journey Designer","Hospitality Data Consultant","Property Management Lead",
    "Travel Partnerships Executive","Hotel Marketing Planner","Guest Engagement Analyst",
    "Resort Strategy Manager","Hospitality Operations Consultant"};
}

else if (companyName == "Ritz-Carlton") {
    return new String[]{"Luxury Guest Services Manager","Resort Experience Architect","Hotel Excellence Director",
    "VIP Relations Specialist","Hospitality Strategy Executive","Luxury Brand Consultant",
    "Hotel Concierge Manager","Event Experience Planner","Property Operations Director",
    "Guest Satisfaction Analyst","Luxury Hospitality Designer","Room Services Executive",
    "Travel Experience Strategist","Resort Innovation Manager","Premium Services Planner",
    "Customer Loyalty Director","Luxury Property Analyst","Hospitality Excellence Coach",
    "Resort Expansion Consultant","Hotel Operations Executive"};
}

else if (companyName == "Bayer") {
    return new String[]{"Agricultural Research Scientist","Crop Protection Specialist","Pharma Innovation Engineer",
    "Healthcare Data Analyst","Agrochemical Formulation Expert","Clinical Trials Coordinator",
    "Seed Technology Specialist","Biotech Development Manager","Plant Science Researcher",
    "Medical Affairs Consultant","Pharmaceutical Compliance Officer","Crop Yield Analyst",
    "Life Sciences Engineer","Bioprocess Innovation Specialist","Health Solutions Planner",
    "Regulatory Affairs Strategist","Agricultural Systems Analyst","Drug Safety Engineer",
    "Sustainability Research Analyst","Life Sciences Consultant"};
}

else if (companyName == "Novartis") {
    return new String[]{"Drug Development Scientist","Clinical Program Manager","Biotech Manufacturing Lead",
    "Medical Innovation Analyst","Therapeutics Research Engineer","Healthcare Compliance Manager",
    "Pharma Supply Specialist","Medical Data Scientist","Biopharma Strategy Consultant",
    "Clinical Monitoring Lead","Quality Assurance Pharmacologist","Pharma Operations Engineer",
    "Medical Product Analyst","Drug Discovery Specialist","Clinical Documentation Lead",
    "Healthcare Analytics Manager","Pharma Distribution Analyst","Therapy Innovation Planner",
    "Regulatory Affairs Engineer","Biotech Process Consultant"};
}

else if (companyName == "GlaxoSmithKline") {
    return new String[]{"Vaccine Research Scientist","Drug Safety Specialist","Clinical Analytics Engineer",
    "Pharmaceutical Production Planner","Healthcare Innovation Manager","Medical Data Analyst",
    "Biotech Laboratory Supervisor","Pharma Validation Specialist","Therapeutics Consultant",
    "Drug Manufacturing Strategist","Medical Compliance Planner","Biopharma Operations Lead",
    "Clinical Systems Engineer","Pharma Risk Analyst","Healthcare Strategy Executive",
    "Regulatory Documentation Specialist","Drug Testing Engineer","Pharma Logistics Manager",
    "Clinical Innovation Analyst","Medical Affairs Strategist"};
}

else if (companyName == "Air Canada") {
    return new String[]{"Flight Network Engineer","Fleet Strategy Manager","Passenger Experience Planner",
    "Aviation Operations Analyst","Aircraft Maintenance Coordinator","Airline Systems Developer",
    "Cargo Operations Specialist","Flight Safety Auditor","Airport Coordination Analyst",
    "Crew Resource Manager","Aviation Risk Consultant","Flight Data Specialist",
    "Aircraft Performance Analyst","Ground Services Engineer","Airline Revenue Planner",
    "Aviation Technology Consultant","Route Development Engineer","Airline Compliance Manager",
    "Flight Planning Analyst","Airport Infrastructure Strategist"};
}

else if (companyName == "Singapore Airlines") {
    return new String[]{"International Flight Planner","Cabin Experience Specialist","Fleet Optimization Analyst",
    "Aviation Services Manager","Passenger Relations Executive","Airport Systems Engineer",
    "Flight Operations Strategist","Airline IT Consultant","Aircraft Engineering Planner",
    "Safety Compliance Manager","Cargo Services Analyst","Flight Performance Specialist",
    "Airline Marketing Strategist","Aviation Data Engineer","Ground Handling Supervisor",
    "Crew Scheduling Manager","Route Strategy Consultant","Aviation Innovation Analyst",
    "Aircraft Maintenance Strategist","Airline Customer Experience Director"};
}

else if (companyName == "Cathay Pacific") {
    return new String[]{"Airline Network Planner","Cabin Services Analyst","Aviation Fleet Coordinator",
    "Flight Safety Engineer","Airport Experience Manager","Aircraft Reliability Specialist",
    "Aviation Logistics Engineer","Passenger Operations Analyst","Flight Performance Consultant",
    "Airline Technology Specialist","Cargo Strategy Analyst","Aircraft Systems Planner",
    "Aviation Compliance Strategist","Ground Operations Manager","Airline Data Analyst",
    "Crew Performance Consultant","Flight Systems Engineer","Airport Infrastructure Analyst",
    "Airline Revenue Consultant","Fleet Operations Strategist"};
}

else if (companyName == "ANA") {
    return new String[]{"Domestic Route Planner","Cabin Crew Coordinator","Flight Safety Supervisor",
    "Airline Operations Analyst","Aircraft Engineering Lead","Passenger Services Planner",
    "Airport Systems Analyst","Aviation Risk Officer","Flight Data Manager",
    "Airline IT Infrastructure Specialist","Cargo Operations Consultant","Fleet Performance Planner",
    "Aviation Quality Auditor","Flight Scheduling Analyst","Aircraft Maintenance Planner",
    "Airline Compliance Strategist","Airport Operations Consultant","Crew Resource Planner",
    "Aviation Strategy Manager","Flight Systems Analyst"};
}
else if (companyName == "Volkswagen") {
    return new String[]{"Automotive Platform Architect","EV Systems Engineer","Vehicle Assembly Planner",
    "Automotive Electronics Analyst","Manufacturing Robotics Supervisor","Car Performance Tester",
    "Mobility Software Engineer","Vehicle Safety Compliance Officer","Production Control Manager",
    "Automotive Supply Strategist","Chassis Integration Engineer","Emission Regulation Specialist",
    "Factory Automation Designer","Infotainment Systems Analyst","Battery Innovation Engineer",
    "Quality Inspection Lead","Vehicle Certification Engineer","Industrial Process Analyst",
    "Mobility Innovation Consultant","Automotive Systems Strategist"};
}

else if (companyName == "Ford") {
    return new String[]{"Electric Powertrain Engineer","Automotive Manufacturing Analyst",
    "Vehicle Simulation Specialist","Mobility Platform Developer","Automotive Quality Auditor",
    "Assembly Line Optimization Engineer","EV Charging Systems Planner","Vehicle Systems Architect",
    "Manufacturing Data Analyst","Car Diagnostics Engineer","Factory Logistics Coordinator",
    "Automotive R&D Consultant","Emission Systems Engineer","Vehicle Testing Strategist",
    "Production Engineering Manager","Smart Mobility Planner","Automotive IT Specialist",
    "Vehicle Dynamics Analyst","Manufacturing Safety Engineer","Mobility Solutions Designer"};
}

else if (companyName == "General Motors") {
    return new String[]{"Autonomous Systems Engineer","EV Battery Analyst","Vehicle Integration Specialist",
    "Automotive Digital Architect","Manufacturing Efficiency Planner","Vehicle Safety Engineer",
    "Mobility Innovation Analyst","Production Systems Engineer","Connected Car Developer",
    "Assembly Operations Manager","Automotive Data Engineer","Emission Testing Consultant",
    "Factory Systems Designer","Vehicle Certification Analyst","Automotive UX Specialist",
    "Mobility Strategy Planner","Powertrain Systems Engineer","Industrial Automation Lead",
    "Vehicle Lifecycle Manager","Smart Transportation Consultant"};
}

else if (companyName == "Uber Freight") {
    return new String[]{"Freight Marketplace Engineer","Logistics Optimization Analyst",
    "Carrier Operations Manager","Supply Matching Specialist","Freight Pricing Analyst",
    "Shipment Tracking Engineer","Transportation Network Planner","Fleet Analytics Specialist",
    "Logistics Platform Developer","Freight Compliance Officer","Route Intelligence Engineer",
    "Carrier Performance Analyst","Load Planning Consultant","Freight Security Analyst",
    "Logistics Risk Manager","Transportation Data Scientist","Freight Settlement Analyst",
    "Supply Chain Systems Engineer","Distribution Optimization Specialist","Logistics Strategy Manager"};
}

else if (companyName == "Maersk") {
    return new String[]{"Global Shipping Planner","Port Operations Engineer","Container Logistics Analyst",
    "Maritime Route Strategist","Cargo Handling Supervisor","Freight Forwarding Specialist",
    "Supply Chain Network Designer","Vessel Performance Analyst","International Trade Consultant",
    "Port Infrastructure Planner","Marine Operations Engineer","Shipping Compliance Officer",
    "Global Logistics Strategist","Warehouse Distribution Planner","Transport Risk Analyst",
    "Maritime Systems Engineer","Cargo Documentation Specialist","Fleet Coordination Manager",
    "Ocean Freight Analyst","Logistics Innovation Lead"};
}

else if (companyName == "Caterpillar") {
    return new String[]{"Heavy Equipment Engineer","Construction Systems Designer","Mining Machinery Analyst",
    "Industrial Hydraulics Specialist","Equipment Testing Engineer","Mechanical Systems Planner",
    "Industrial Manufacturing Manager","Product Reliability Engineer","Construction Technology Consultant",
    "Equipment Lifecycle Analyst","Heavy Machinery Designer","Industrial Automation Planner",
    "Mining Equipment Specialist","Power Systems Engineer","Field Service Engineer",
    "Industrial Safety Consultant","Mechanical Innovation Engineer","Equipment Performance Analyst",
    "Manufacturing Quality Supervisor","Heavy Industry Strategist"};
}

else if (companyName == "John Deere") {
    return new String[]{"Agricultural Machinery Engineer","Farm Equipment Designer","Precision Farming Analyst",
    "Agro Automation Specialist","Tractor Systems Engineer","Harvest Technology Planner",
    "Agricultural Data Engineer","Smart Irrigation Specialist","Farm Robotics Developer",
    "Equipment Manufacturing Supervisor","Agro Supply Analyst","Field Testing Engineer",
    "Crop Monitoring Consultant","Agro Innovation Manager","Machine Reliability Analyst",
    "Agricultural Systems Planner","Farm Equipment Strategist","Industrial Safety Manager",
    "Agro Production Analyst","Precision Equipment Engineer"};
}

else if (companyName == "BASF") {
    return new String[]{"Chemical Process Engineer","Polymer Research Scientist","Industrial Chemistry Analyst",
    "Material Innovation Engineer","Chemical Production Planner","Process Safety Specialist",
    "Industrial Coatings Developer","Chemical Compliance Officer","Petrochemical Analyst",
    "Manufacturing Chemistry Consultant","Chemical Testing Engineer","Industrial Solutions Manager",
    "Specialty Chemicals Strategist","Lab Validation Specialist","Process Optimization Consultant",
    "Chemical Supply Planner","Industrial Research Engineer","Environmental Compliance Analyst",
    "Material Science Consultant","Chemical Systems Designer"};
}

else if (companyName == "Chevron") {
    return new String[]{"Upstream Exploration Engineer","Refinery Operations Analyst","Oilfield Development Planner",
    "Petroleum Geologist","Drilling Safety Engineer","Energy Risk Consultant",
    "Hydrocarbon Processing Specialist","Pipeline Systems Engineer","Energy Market Analyst",
    "Production Optimization Engineer","Offshore Platform Manager","Fuel Technology Specialist",
    "Energy Compliance Officer","Well Integrity Engineer","Gas Processing Analyst",
    "Energy Infrastructure Planner","Petroleum Logistics Consultant","Environmental Impact Analyst",
    "Energy Strategy Manager","Oil Trading Specialist"};
}

else if (companyName == "TotalEnergies") {
    return new String[]{"Renewable Portfolio Manager","Solar Farm Engineer","Energy Storage Analyst",
    "Oil and Gas Strategist","Sustainable Energy Planner","Hydrogen Technology Engineer",
    "Power Market Analyst","Offshore Wind Specialist","Carbon Reduction Consultant",
    "Energy Infrastructure Architect","Gas Operations Engineer","Clean Energy Researcher",
    "Energy Compliance Strategist","Green Technology Analyst","Power Generation Engineer",
    "Energy Investment Consultant","Sustainable Projects Manager","Energy Analytics Specialist",
    "Fuel Distribution Engineer","Energy Innovation Advisor"};
}

else if (companyName == "HSBC India") {
    return new String[]{"Retail Credit Analyst","Banking Technology Engineer","Digital Lending Specialist",
    "Wealth Advisory Planner","Risk Control Manager","Investment Banking Consultant",
    "Trade Finance Analyst","Customer Portfolio Manager","Financial Compliance Auditor",
    "Banking Systems Architect","Relationship Banking Executive","Credit Operations Specialist",
    "Regulatory Reporting Engineer","Loan Processing Analyst","Capital Markets Specialist",
    "Treasury Risk Analyst","Financial Data Engineer","Investment Advisory Strategist",
    "Retail Banking Planner","Corporate Lending Manager"};
}

else if (companyName == "Standard Chartered") {
    return new String[]{"Global Markets Strategist","Corporate Banking Advisor","Financial Risk Engineer",
    "Digital Banking Developer","Investment Portfolio Manager","Compliance Monitoring Lead",
    "Treasury Planning Analyst","Credit Risk Consultant","Wealth Management Executive",
    "Trade Operations Specialist","Financial Controls Engineer","Customer Relationship Manager",
    "Regulatory Affairs Consultant","Financial Analytics Specialist","Banking Platform Engineer",
    "Retail Strategy Analyst","Capital Allocation Planner","Corporate Finance Consultant",
    "Operational Risk Specialist","Digital Finance Strategist"};
}

else if (companyName == "Barclays") {
    return new String[]{"Investment Banking Analyst","Credit Portfolio Engineer","Treasury Solutions Consultant",
    "Retail Banking Manager","Financial Strategy Planner","Compliance Systems Analyst",
    "Derivatives Operations Specialist","Corporate Risk Analyst","Capital Markets Advisor",
    "Wealth Advisory Consultant","Digital Banking Architect","Loan Portfolio Manager",
    "Market Intelligence Analyst","Banking Infrastructure Engineer","Financial Audit Specialist",
    "Customer Finance Planner","Regulatory Compliance Analyst","Financial Innovation Manager",
    "Retail Lending Executive","Investment Systems Engineer"};
}

else if (companyName == "BNP Paribas") {
    return new String[]{"Corporate Finance Advisor","Investment Risk Analyst","Retail Banking Strategist",
    "Asset Management Planner","Compliance Governance Specialist","Capital Markets Engineer",
    "Credit Strategy Analyst","Treasury Solutions Manager","Financial Operations Consultant",
    "Customer Wealth Planner","Banking Technology Specialist","Loan Risk Engineer",
    "Financial Reporting Manager","Portfolio Risk Consultant","Digital Finance Architect",
    "Corporate Lending Advisor","Banking Data Analyst","Regulatory Risk Manager",
    "Investment Advisory Engineer","Retail Banking Consultant"};
}

else if (companyName == "ING Group") {
    return new String[]{"Digital Banking Strategist","Retail Credit Planner","Investment Systems Analyst",
    "Corporate Finance Engineer","Compliance Risk Consultant","Treasury Analytics Specialist",
    "Customer Relationship Planner","Financial Data Consultant","Capital Markets Planner",
    "Loan Portfolio Strategist","Banking Infrastructure Analyst","Financial Governance Manager",
    "Wealth Solutions Consultant","Operational Risk Planner","Regulatory Affairs Specialist",
    "Digital Lending Architect","Retail Strategy Consultant","Credit Systems Analyst",
    "Investment Portfolio Planner","Corporate Banking Strategist"};
}
else if (companyName == "Adobe Systems") {
    return new String[]{"Creative Cloud Engineer","Digital Media Solutions Architect","Experience Platform Developer",
    "Document Cloud Specialist","UI Design Systems Engineer","Digital Publishing Analyst",
    "Marketing Automation Consultant","Graphic Rendering Engineer","Content Personalization Architect",
    "Creative Tools Product Manager","Video Processing Engineer","Digital Asset Management Specialist",
    "Web Experience Developer","Brand Analytics Consultant","Cloud Media Engineer",
    "Illustration Platform Designer","Digital Marketing Scientist","Customer Journey Architect",
    "Creative Workflow Engineer","Content Intelligence Analyst"};
}

else if (companyName == "KPMG") {
    return new String[]{"Audit Advisory Consultant","Tax Compliance Analyst","Risk Advisory Manager",
    "Corporate Governance Specialist","Financial Forensics Investigator","Management Consulting Advisor",
    "Regulatory Reporting Specialist","Internal Audit Strategist","Business Transformation Consultant",
    "Enterprise Risk Analyst","Valuation Services Consultant","Digital Audit Engineer",
    "Accounting Systems Advisor","Cyber Risk Consultant","Financial Due Diligence Analyst",
    "Operational Excellence Advisor","Compliance Monitoring Specialist","Advisory Data Analyst",
    "Corporate Tax Strategist","Global Mobility Consultant"};
}

else if (companyName == "Deloitte") {
    return new String[]{"Business Consulting Analyst","Technology Advisory Consultant","Financial Risk Specialist",
    "Strategy and Operations Advisor","Enterprise Architecture Consultant","Cybersecurity Advisory Lead",
    "Audit Analytics Engineer","Human Capital Consultant","Tax Technology Specialist",
    "Digital Transformation Advisor","Mergers Advisory Consultant","Cloud Strategy Consultant",
    "Data Governance Specialist","Sustainability Consulting Lead","Innovation Strategy Analyst",
    "IT Risk Consultant","Corporate Finance Advisor","Process Improvement Specialist",
    "Digital Enablement Manager","Regulatory Advisory Consultant"};
}

else if (companyName == "PwC") {
    return new String[]{"Assurance Services Consultant","Financial Advisory Specialist","Tax Advisory Manager",
    "Risk Assurance Analyst","Corporate Finance Consultant","Deals Strategy Advisor",
    "Digital Trust Specialist","Business Recovery Consultant","Accounting Advisory Engineer",
    "Forensic Audit Specialist","Compliance Risk Advisor","Data Analytics Consultant",
    "Governance Risk Specialist","Internal Controls Analyst","Technology Risk Consultant",
    "Capital Projects Advisor","Enterprise Advisory Lead","Sustainability Reporting Analyst",
    "Performance Improvement Consultant","Financial Compliance Strategist"};
}

else if (companyName == "EY") {
    return new String[]{"Assurance Transformation Consultant","Tax Strategy Advisor","Risk Consulting Analyst",
    "Transaction Advisory Specialist","Digital Advisory Consultant","Corporate Restructuring Advisor",
    "Governance Risk Consultant","Financial Accounting Specialist","Business Innovation Consultant",
    "Technology Transformation Analyst","Sustainability Advisory Consultant","Cybersecurity Advisory Analyst",
    "Forensic Technology Specialist","Enterprise Performance Consultant","Capital Markets Advisor",
    "Regulatory Compliance Consultant","Audit Technology Engineer","Strategy Execution Specialist",
    "Business Valuation Analyst","Operational Advisory Consultant"};
}

else if (companyName == "LVMH") {
    return new String[]{"Luxury Brand Manager","Fashion Product Strategist","Retail Excellence Director",
    "Luxury Marketing Analyst","Premium Customer Experience Designer","High-End Merchandising Specialist",
    "Global Fashion Planner","Luxury Supply Chain Analyst","Brand Portfolio Manager",
    "Fashion Innovation Consultant","Retail Expansion Strategist","Luxury Retail Architect",
    "Premium Store Operations Manager","Luxury E-commerce Analyst","Creative Brand Consultant",
    "Fashion Trend Analyst","Luxury Distribution Specialist","Customer Loyalty Director",
    "High-End Product Manager","Luxury Market Intelligence Analyst"};
}

else if (companyName == "Rolex") {
    return new String[]{"Luxury Watch Engineer","Precision Manufacturing Specialist","Horology Research Analyst",
    "Timepiece Design Architect","Premium Product Quality Manager","Luxury Retail Consultant",
    "Mechanical Movement Engineer","Craftsmanship Innovation Specialist","High-End Sales Strategist",
    "Luxury Brand Ambassador","Precision Testing Engineer","Watchmaking Systems Analyst",
    "Luxury Supply Planner","Product Authenticity Specialist","Premium Market Strategist",
    "Luxury Experience Designer","Mechanical Assembly Expert","Heritage Brand Consultant",
    "Luxury Production Manager","Fine Timepiece Analyst"};
}		
        else {
            System.out.println("Company not found");
            return new String[0];
        }
    }

    static void displayJobNames(String[] jobs) {
        for (int i = 0; i < jobs.length; i++) {
            System.out.println(jobs[i]);
        }
    }
}