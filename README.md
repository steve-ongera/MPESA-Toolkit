# M-PESA Toolkit

A console-based mobile money management system implemented in Java. This application simulates core M-PESA functionalities including money transfers, withdrawals, deposits, and balance inquiries.

## Features

- **Send Money** - Transfer funds to a recipient using their phone number
- **Withdraw** - Withdraw cash from your M-PESA account
- **Deposit** - Add funds to your M-PESA account
- **Check Balance** - View your current account balance
- **Transaction Validation** - Built-in checks to prevent overdrafts and invalid transactions

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- Command line interface (Terminal, Command Prompt, or PowerShell)
- Text editor or IDE (VS Code, IntelliJ IDEA, Eclipse, or Notepad)

## Installation

1. Clone or download the repository to your local machine
2. Navigate to the project directory

## Compilation

Compile the program using:

```bash
javac MpesaToolkit.java
```

## Usage

Run the application:

```bash
java MpesaToolkit
```

### Menu Options

Upon running, you'll see the following menu:

```
===== M-PESA TOOLKIT =====
1. Send Money
2. Withdraw
3. Deposit
4. Check Balance
5. Exit
```

### Initial Configuration

- Starting balance: KES 5,000.00
- All transactions are validated against available balance
- Negative amounts are rejected automatically

### Sample Workflow

```
Choose an option: 1
Enter recipient phone number: 0712345678
Enter amount to send: 1000
✅ Sent 1000.0 to 0712345678

Choose an option: 4
💰 Your balance is: 4000.0
```

## Technical Details

### Architecture

- **Language**: Java
- **Design Pattern**: Procedural with static methods
- **Input Handling**: Scanner class for console input
- **Data Storage**: In-memory (static variable)

### Key Components

| Method | Description |
|--------|-------------|
| `sendMoney()` | Processes money transfer with validation |
| `withdraw()` | Handles cash withdrawal requests |
| `deposit()` | Manages deposit transactions |
| `checkBalance()` | Displays current account balance |

### Transaction Validation

The system implements the following validation rules:

- Amount must be greater than zero
- Withdrawals and transfers cannot exceed available balance
- Invalid inputs trigger appropriate error messages

## File Structure

```
.
├── MpesaToolkit.java    # Main application file
└── README.md            # Documentation
```

## Limitations

- No persistent storage (data resets on program termination)
- Single user account simulation
- No transaction history or mini-statement feature
- No PIN authentication
- No network simulation or actual payment processing

## Future Enhancements

Potential features for expansion:

- Transaction history using ArrayList
- Multiple user accounts with authentication
- Transaction receipt generation
- Persistent data storage (file or database)
- Transaction limits and daily caps
- Service charge calculations
- Airtime purchase functionality
- Bill payment integration

## Error Handling

The application handles common error scenarios:

- Insufficient balance notifications
- Invalid menu selections
- Negative or zero amount rejections
- Input type mismatch handling

## License

This project is available for educational and learning purposes.

## Contributing

This is a learning project. Feel free to fork and extend functionality as needed.

## Contact

For questions or suggestions regarding this project, please open an issue in the repository.

---

**Note**: This is a simulation tool for educational purposes only. It does not connect to actual M-PESA services or process real transactions.