import * as readline from "readline";

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

type InputHandler = (input: string) => void;

rl.question("", (line1: string) => {
    const [N, D] = line1.split(" ").map(Number);
    rl.question("", (S: string) => {
        let ans = 0;
        for (const s of S) {
            if (s === ".") {
                ans++;
            }
        }
        console.log(ans + D);
        rl.close();
    });
});
