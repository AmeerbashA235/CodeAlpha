import email
import re

def analyze_email_header(eml_file_path):

    with open(eml_file_path, "rb") as f:
        msg = email.message_from_binary_file(f)

    print("=" * 60)
    print("     Email Header Security Audit")
    print("=" * 60)

    print("Subject:", msg.get("Subject"))
    print("Claimed From:", msg.get("From"))
    print("Return-Path:", msg.get("Return-Path"))
    print("Reply-To:", msg.get("Reply-To"))

    auth_results = msg.get("Authentication-Results", "Not found")
    print("Authentication Results:", auth_results)

    received_headers = msg.get_all("Received", [])

    print("\nTotal Transmission Hops:", len(received_headers))

    for idx, hop in enumerate(received_headers):

        ips = re.findall(
            r"\b(?:[0-9]{1,3}\.){3}[0-9]{1,3}\b",
            hop
        )

        print("Hop", idx + 1, "IP found:", ips)


if __name__ == "__main__":
    analyze_email_header("sample_phish.eml")