pub fn main() {
    let n: i16 = read_input().trim().parse().unwrap_or_default();

    let mut state_changes = 0;
    let mut last_state: bool = match_boolean(read_input().trim().parse().unwrap_or_default());
    for _index in 0..n - 1 {
        let state: bool = match_boolean(read_input().trim().parse().unwrap_or_default());
        if state ^ last_state {
            state_changes += 1;
        }
        last_state = state
    }
    println!("{}", state_changes)
}

fn read_input() -> String {
    let mut temp = String::new();
    std::io::stdin().read_line(&mut temp).unwrap_or_default();
    temp
}

fn match_boolean(n: i16) -> bool {
    match n {
        0 => false,
        1 => true,
        _ => false,
    }
}
