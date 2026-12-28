<p align="center">
  <img src="assets/banner.svg" alt="JavaFX Slot Machine Banner" width="100%"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/JavaFX-21.0.6-FF6B35?style=for-the-badge&logo=openjdk&logoColor=white" alt="JavaFX"/>
  <img src="https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
  <img src="https://img.shields.io/badge/UI-FXML%20Two--Scene-F59E0B?style=for-the-badge" alt="FXML"/>
  <img src="https://img.shields.io/badge/Project-University%20Final-10B981?style=for-the-badge" alt="University Final"/>
</p>

A desktop **Slot Machine casino game** built with **JavaFX 21**, **FXML**, and **Maven**. Create a player account, pick your starting bankroll with a slider, pull the animated lever, and chase the **$2,000 Triple-777 Jackpot**.

---

## 🎰 Reel Symbols & Payout Table

<p align="center">
  <table>
    <tr>
      <td align="center"><img src="src/main/resources/com/example/slotmachine/images/777.png" width="60"/><br/><b>777</b></td>
      <td align="center"><img src="src/main/resources/com/example/slotmachine/images/diamond.png" width="60"/><br/><b>Diamond</b></td>
      <td align="center"><img src="src/main/resources/com/example/slotmachine/images/cheryychery.png" width="60"/><br/><b>Cherry</b></td>
      <td align="center"><img src="src/main/resources/com/example/slotmachine/images/grape.png" width="60"/><br/><b>Grape</b></td>
      <td align="center"><img src="src/main/resources/com/example/slotmachine/images/lemon.png" width="60"/><br/><b>Lemon</b></td>
      <td align="center"><img src="src/main/resources/com/example/slotmachine/images/watermelon.png" width="60"/><br/><b>Watermelon</b></td>
    </tr>
  </table>
</p>

| Combination | Payout | Notes |
| :--- | :---: | :--- |
| `777` + `777` + `777` | **$2,000** | Grand Jackpot |
| `Diamond` + `Diamond` + `Diamond` | **$1,000** | High Roller Win |
| Any other 3 matching symbols | **$500** | Triple Fruit Match |
| Double `777` or Double `Diamond` | **$250** | Bonus Pair |
| Spin Cost | **-$100** | Deducted per pull |

---

## ✨ Inside the Code

```mermaid
flowchart LR
    A["Login Screen\ngirisekrani.fxml"] -->|Name, Password &amp;\nBalance Slider| B["giriscontroller\nHashMap Ledger"]
    B -->|setPlayerData| C["Slot Cabinet\nhello-view.fxml"]
    C -->|Spin Button or\nClickable Lever| D["Timeline Animation\n15 × 75ms frames"]
    D --> E["Payout Check &\nBalance Update"]
    E -->|Log Out| B
```

<table>
  <tr>
    <td width="50%" align="center">
      <b>Spin Animation &amp; Payout Logic</b><br/>
      <img src="assets/code-spin.svg" alt="HelloController handleSpin" width="100%"/>
    </td>
    <td width="50%" align="center">
      <b>Multi-Player Login &amp; Balance Persistence</b><br/>
      <img src="assets/code-login.svg" alt="giriscontroller handleLogin" width="100%"/>
    </td>
  </tr>
</table>

---

## 📂 Project Structure

| File | Description |
| :--- | :--- |
| `HelloApplication.java` | Launches the JavaFX stage (`800×580`, non-resizable) on `girisekrani.fxml`. |
| `Launcher.java` | Wrapper entry point calling `Application.launch(...)`. |
| `giriscontroller.java` | Manages login, password check, starting balance `Slider`, and `HashMap` player ledgers (`moneyDefteri`, `passwordDefteri`). |
| `HelloController.java` | Drives the 3-reel `Timeline` animation, lever image swap (`kolyuk.jpg` ↔ `kolas.png`), payout calculation, and logout save. |
| `girisekrani.fxml` / `hello-view.fxml` | Gold-and-espresso themed JavaFX layouts built in Scene Builder. |

---

## 🛠️ Run It Locally

```bash
# Run with Maven Wrapper (Windows)
./mvnw.cmd clean javafx:run

# Run with Maven Wrapper (macOS / Linux)
./mvnw clean javafx:run
```

> **Tip:** Both the **Spin** button and the **slot lever image** trigger a pull! Log out anytime to save your balance in memory and switch players.
