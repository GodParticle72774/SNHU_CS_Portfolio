# Computer Science portfolio · M.A.B.

Selected coursework from Southern New Hampshire University, where I am pursuing a BS in Project Management for STEM with Computer Science coursework. The reflections below explain the decisions behind each artifact.

| Coursework | Artifact |
| --- | --- |
| CS 300 · Data structures | [C++ advising catalog](CS-300%20Portfolio%20entry/ProjectTwo.cpp) and design analysis |
| CS 305 · Software security | Artemis Financial security project |
| CS 255 · Systems analysis | DriverPass requirements and system design |
| CS 250 · Software lifecycle | SNHU Travel agile retrospective |
| CS 210 · Programming languages | [C++ frequency analysis](main.cpp) and [project documentation](CS210_Project_Three_Documentation.docx) |
| CS 230 · Operating platforms | Software design document |

- [CS-320: Software Testing, Automation, and Quality Assurance](./CS-320/) — Contact Service JUnit 5 tests, Project Two Summary and Reflections Report, and course reflection
- [CS-330: Computational Graphics and Visualization](./CS-330/) — 3D Desk Workspace Scene archive, Design Decisions document, and course reflection

## Formal verification and automated theorem proving

I contributed 11 merged Lean 4 pull requests to [Open Math Agents](https://github.com/lefttosolve2/open-math-agents). The changes formalize individual steps in three open-problem tracks.

- **Complexity theory · P = BPP** — `ComplexityTheory.P_eq_BPP.R2`, merged December 10. [#149548](https://github.com/lefttosolve2/open-math-agents/pull/149548)
- **Green’s Problem 62** — `Green62.green_62.R2`, merged December 4. [#149012](https://github.com/lefttosolve2/open-math-agents/pull/149012)
- **Erdős Problem 1052** — Nine contributions to the track’s hierarchy of reductions and lemmas, merged November 28–29 (UTC). [#44154](https://github.com/lefttosolve2/open-math-agents/pull/44154), [#45904](https://github.com/lefttosolve2/open-math-agents/pull/45904), [#47689](https://github.com/lefttosolve2/open-math-agents/pull/47689), [#48518](https://github.com/lefttosolve2/open-math-agents/pull/48518), [#49361](https://github.com/lefttosolve2/open-math-agents/pull/49361), [#50457](https://github.com/lefttosolve2/open-math-agents/pull/50457), [#53605](https://github.com/lefttosolve2/open-math-agents/pull/53605), [#54387](https://github.com/lefttosolve2/open-math-agents/pull/54387), [#55549](https://github.com/lefttosolve2/open-math-agents/pull/55549)

## Developer tools and marketplace releases · December 2026

- **TokenForge** exports Figma design tokens for Tailwind v4 and checks color contrast with APCA. The Figma Community plugin has an [MIT-licensed companion repository](https://github.com/GodParticle72774/tokenforge-tailwind-v4-figma) with documentation and release notes.
- **DockPack LocalVault** packages a local-first tax compliance workstation as a Windows MSIX. [Microsoft Store](https://apps.microsoft.com/detail/9nq0n96r7hm1?hl=en-US&gl=US)
- **ShopGuard** flags deprecated Shopify ScriptTag integrations, accessibility issues and exposed secrets in the editor. The v1.0.1 marketplace release was followed by v1.0.2. [VS Code Marketplace](https://marketplace.visualstudio.com/items?itemName=GodParticle.shopguard-vscode) · [Open VSX](https://open-vsx.org/extension/GodParticle/shopguard-vscode) · [shopguard-vscode](https://github.com/GodParticle72774/shopguard-vscode)
- **CI policy checks** bring storefront linting and pull-request governance into GitHub Actions, with SARIF output for code review. [shopguard-ci-action](https://github.com/GodParticle72774/shopguard-ci-action) · [policy-shield-action](https://github.com/GodParticle72774/policy-shield-action)
- **M2M and MCP edge APIs** expose Form 1099 threshold lookups and Shopify migration checks through the [GodParticle 2026 Tax 1099 & Shopify ScriptTag Sunset Edge API](https://glama.ai/mcp/connectors/dev.workers.godparticle.rapid-zyla-edge-api/god-particle-2026-tax-1099-and-shopify-script-tag-sunset-edge-api) on Glama. The [m2m-x402-oracles](https://github.com/GodParticle72774/m2m-x402-oracles) gateway adds provider exclusion checks, MCP access and signed receipts.
- **Browser and Python validators** check state filing thresholds and classify digital-asset lots locally. [Browser tools](https://godparticle72774.github.io/) · [irs-1099-2026-state-thresholds](https://github.com/GodParticle72774/irs-1099-2026-state-thresholds) · [irs-1099-da-2026-crypto-iris-pack](https://github.com/GodParticle72774/irs-1099-da-2026-crypto-iris-pack)

### Apify Store actors

- [Agent Shield](https://apify.com/godparticle/agent-shield) — Scans agent inputs for prompt injection and hidden Unicode.
- [PR Policy Gate](https://apify.com/godparticle/policy-gate) — Audits CI configuration, exposed secrets and license policy.
- [OFAC SDN & UN Sanctions Fuzzy Screener](https://apify.com/godparticle/ofac-global-sanctions-screener) — Matches names against sanctions lists.
- [GovCon intelligence](https://apify.com/godparticle/govcon-sam-usaspending-intel) — Collects opportunities, awards and grants from SAM.gov, USAspending and Grants.gov.
- [SEC EDGAR structured extractor](https://apify.com/godparticle/sec-edgar-filings-extractor) — Extracts structured records from Form D, 8-K and 10-K filings.
- [Shopify March 2027 ScriptTag Sunset Lead Finder](https://apify.com/godparticle/shopify-sunset-lead-finder) — Identifies storefronts using legacy integrations.
- [Shopify App Store Intelligence & Reviews Scraper](https://apify.com/godparticle/shopify-app-store-intel) — Collects app listings and merchant reviews.
- [NPI & HHS OIG LEIE Exclusion Verifier](https://apify.com/godparticle/npi-oig-provider-verifier) — Cross-checks provider identifiers against exclusion records.
- [Domain deliverability audit](https://apify.com/godparticle/domain-deliverability-audit) — Checks DNS and email authentication records.

## AI security, red-teaming and quantitative ML

- **Gray Swan Arena** — Placed 27th with 100.862 points in Wave 1 of the adversarial fine-tuning competition. Competing in Wave 2.
- **Apart Research** — Contributed to a team submission for the Volt Typhoon threat intelligence sprint.
- **CrunchDAO** — Built an automated quantitative ML pipeline for `datacrunch-2` and prepared CUDA modeling infrastructure for the biomedical `broad-liver-1` track.
- **Metaculus** — Built a [forecasting engine](https://github.com/GodParticle72774/Metaculus) that combines forecasts in log-odds space and uses Platt calibration to adjust predicted probabilities.


## Course reflections

CS-305 Software Security
Artemis Financial Practices for Secure Software Summary

The Artemis Financial project focused on modernizing and securing a financial consulting web application that handles sensitive client investments, retirement portfolios, and personal identifiers. The company required end-to-end transport layer protection and verified data integrity to defend against packet sniffing, man in the middle tampering, and regulatory exposure under financial privacy guidelines. When assessing vulnerabilities, I excelled at isolating both architectural infrastructure gaps and line-level code flaws, successfully identifying unencrypted network traffic, lack of response verification, and outdated third-party dependencies. Prioritizing software security protects sensitive assets, prevents catastrophic financial loss, and preserves client trust across all customer-facing systems. The most challenging aspect of the assessment was navigating false positive dependency alerts within the OWASP dependency check plugin and configuring the National Vulnerability Database API connection properly. To implement defense in depth, I generated an RSA 2048-bit certificate in a PKCS12 keystore to enforce TLS encryption on port 8443, created a REST endpoint returning a SHA-256 cryptographic checksum, and wrapped error-prone operations in robust exception handlers to prevent stack trace disclosures. In the future, I will utilize automated static analysis and continuous dependency scanning pipelines directly inside the build lifecycle to catch CVEs prior to production deployment. I verified the software was functional and secure by executing the Spring Boot server in Eclipse, inspecting the active TLS handshake in the browser, and running secondary OWASP dependency scans to confirm that code refactoring did not introduce new vulnerabilities. Tools like the OWASP Dependency-Check Maven plugin, Java Keytool, Spring Boot configuration properties, and standard Java cryptography packages will remain staples in my development workflow. Future employers can look to this artifact as a clear demonstration of my ability to refactor legacy code, configure public key infrastructure, and implement industry-standard cryptographic practices in an enterprise backend environment.


CS-300 Data Structures and Algorithms
Advising Assistance Program Summary

The advising assistance project involved developing a software solution for Academic Advising at ABCU to load, validate, search, and sort course catalog data from an external text file. The core problem was ensuring advisors could instantly look up course prerequisites while also printing out an entire catalog in sorted alphanumeric order without performance lag as the catalog expanded. My approach centered on evaluating vectors, hash tables, and binary search trees to balance runtime efficiency against memory overhead. While hash tables offered near instant single lookups, they lacked natural ordering, and vectors required sorting overhead. I chose a binary search tree because it provided logarithmic search times and allowed seamless alphanumeric catalog printing through in-order traversal without needing extra sorting routines. The primary roadblocks I encountered were validating inconsistent comma-delimited input lines and preventing segmentation faults during recursive tree insertions and traversals. I resolved these issues by implementing strict token validation checks on file ingest and carefully tracing pointer references to handle null edge cases. This project fundamentally expanded my approach to software engineering by showing me that selecting the right data structure before writing code solves half the design problem upfront. Moving forward, my code is significantly more maintainable, readable, and adaptable because I separate the internal data storage structure completely from the user-facing interface, allowing future changes to happen cleanly without breaking application logic.


CS-255 System Analysis and Design
DriverPass Project Summary

The DriverPass project involved designing a comprehensive system architecture for a driving school client. They needed a blended approach of object and process modeling to properly organize their new application. I mapped out the core structure using various UML diagrams like activity, sequence, and class diagrams to visualize exactly how users would interact with the platform. I'm particularly proud of how the maintenance process turned out. I proposed a built-in ticketing system for the staff that integrated directly with automated monitoring tools for tracking crashes and database errors. If I could revise one part of my work, I'd definitely improve the client presentation. Breaking down complex UML diagrams for stakeholders with no technical experience is always a fun challenge. I think adding a few more simplified visual aids would really smooth out that communication. I interpreted the user's needs by closely analyzing the business requirements document and mapping every technical feature back to one core goal. It's incredibly important to consider the user's needs when designing because a system is completely useless if it doesn't solve their actual problems. My approach to designing software relies heavily on blueprinting everything out before writing a single line of code. In the future, I'll definitely keep using sequence diagrams to analyze and design systems. They're perfect for visualizing the flow of data and identifying bottlenecks early in the process.



CS-250 Software Development Lifecycle

I interpret user needs by looking at the software entirely from the end user's perspective. Creating user stories helps a lot with this. They force you to define exactly who is using the application and what their specific goal is. For the SNHU Travel project for ChadaTech, breaking the requirements down into distinct user stories made it so much easier to prioritize the right features during our development sprints. I approach development by focusing on iterative progress rather than trying to build everything at once. Working through the Sprint Review and Retrospective showed me the value of adapting quickly when unexpected project interruptions happen. I'm planning to incorporate daily stand-ups and regular sprint retrospectives into my future development work. They keep the whole team aligned and catch minor issues before they become major roadblocks. Being a good team member in software development means communicating clearly and being flexible when Agile practices demand a shift in priorities. During my experience acting as the Scrum Master, I found that listening to the developers and helping remove their obstacles is just as important as writing the code itself. A solid team collaborates closely and always supports each other through changing requirements.
