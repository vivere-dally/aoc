const std = @import("std");
const Io = std.Io;

const _2026_2 = @import("_2026_2");

pub fn main(init: std.process.Init) !void {
    const io = init.io;
    const arena: std.mem.Allocator = init.arena.allocator();

    const t0 = std.Io.Clock.awake.now(io);

    const file = try Io.Dir.cwd().openFile(io, "../2026/data/day1p1.txt", .{});
    defer file.close(io);

    var map = std.StringHashMap(u32).init(arena);
    var buf: [64 * 1024]u8 = undefined;
    var reader = file.readerStreaming(io, &buf);
    while (try reader.interface.takeDelimiter('\n')) |line| {
        if (map.getEntry(line)) |entry| {
            entry.value_ptr.* += 1;
        } else {
            try map.put(line, 1);
        }
    }

    const t1 = std.Io.Clock.awake.now(io);

    std.debug.print("res {}\n", .{try part1(arena, &map)});

    const t2 = std.Io.Clock.awake.now(io);

    std.debug.print("load: {d} ns\n", .{std.Io.Timestamp.durationTo(t0, t1).toNanoseconds()});
    std.debug.print("comp: {d} ns\n", .{std.Io.Timestamp.durationTo(t1, t2).toNanoseconds()});
}

const Item = std.StringHashMap(u32).Entry;
fn byCountAsc(_: void, a: Item, b: Item) std.math.Order {
    return std.math.order(a.value_ptr.*, b.value_ptr.*);
}
fn byCountDesc(_: void, a: Item, b: Item) std.math.Order {
    return std.math.order(b.value_ptr.*, a.value_ptr.*);
}
const MinQueue = std.PriorityQueue(Item, void, byCountAsc);
const MaxQueue = std.PriorityQueue(Item, void, byCountDesc);

fn part1(alloc: std.mem.Allocator, counts: *const std.StringHashMap(u32)) !u64 {
    var pq: MaxQueue = .empty;
    defer pq.deinit(alloc);

    try pq.ensureTotalCapacity(alloc, counts.count());

    var it = counts.iterator();
    while (it.next()) |entry| {
        try pq.push(alloc, entry);
    }

    var res: u64 = 1;
    var i: u8 = 1;
    while (pq.pop()) |entry| {
        const num = try std.fmt.parseInt(u32, entry.key_ptr.*, 10);
        res *= num;
        if (i == 3) break;
        i += 1;
    }

    return res;
}
