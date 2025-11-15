const readline = require("readline").createInterface({
  input: process.stdin,
  output: process.stdout
});
readline.question("Enter your age: ", age => {
  if (age >= 18) {
    console.log("you are an adult");
  } else {
    console.log("you are a minor");
  }
  readline.close();
});
