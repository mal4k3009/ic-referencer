package com.example.icexplainer.data

import com.example.icexplainer.R
import com.example.icexplainer.models.Ic

object IcData {
    fun getAllIcs(): List<Ic> {
        return listOf(
            Ic(
                id = 1,
                name = "555 Timer IC",
                shortDescription = "Versatile timer IC for pulse generation and timing applications",
                fullDescription = "The 555 timer is one of the most popular ICs ever made. It can operate in three modes: astable, monostable, and bistable, making it ideal for timing, pulse generation, and oscillator circuits.",
                features = listOf(
                    "Operating voltage: 4.5V to 16V",
                    "Output current: Up to 200mA",
                    "Timing from microseconds to hours",
                    "Temperature stability: 50ppm/°C",
                    "Can sink or source current",
                    "TTL compatible output"
                ),
                applications = listOf(
                    "Pulse width modulation (PWM)",
                    "LED and lamp flashers",
                    "Tone generation for alarms",
                    "Time delay circuits",
                    "Frequency dividers",
                    "Voltage-controlled oscillators"
                ),
                category = "Timers",
                pinDrawableRes = R.drawable.ic_555_timer,
                specifications = mapOf(
                    "Supply Voltage" to "4.5V - 16V",
                    "Supply Current" to "3mA - 6mA",
                    "Output Voltage (High)" to "Vcc - 1.7V",
                    "Output Voltage (Low)" to "0.25V",
                    "Max Output Current" to "200mA"
                )
            ),
            Ic(
                id = 2,
                name = "7805 Voltage Regulator",
                shortDescription = "5V fixed positive voltage regulator",
                fullDescription = "The 7805 is a three-terminal linear voltage regulator that outputs a constant 5V regardless of input voltage variations. Part of the 78xx series where the last two digits represent the output voltage.",
                features = listOf(
                    "Fixed 5V output voltage",
                    "Input voltage range: 7V to 35V",
                    "Output current: Up to 1.5A",
                    "Internal thermal overload protection",
                    "Short circuit current limiting",
                    "No external components required",
                    "Safe operating area protection"
                ),
                applications = listOf(
                    "Power supply for microcontrollers (Arduino, PIC)",
                    "5V power rails in circuits",
                    "Battery-powered projects",
                    "USB power supplies",
                    "Sensor power regulation",
                    "Logic circuit power"
                ),
                category = "Voltage Regulators",
                pinDrawableRes = R.drawable.ic_7805,
                specifications = mapOf(
                    "Input Voltage" to "7V - 35V",
                    "Output Voltage" to "5V ±0.2V",
                    "Output Current" to "1.5A max",
                    "Dropout Voltage" to "2V min",
                    "Operating Temperature" to "0°C to 125°C"
                )
            ),
            Ic(
                id = 3,
                name = "LM317 Adjustable Voltage Regulator",
                shortDescription = "Adjustable voltage regulator (1.25V to 37V)",
                fullDescription = "The LM317 is an adjustable three-terminal positive voltage regulator capable of supplying different output voltages with the addition of two external resistors.",
                features = listOf(
                    "Adjustable output: 1.25V to 37V",
                    "Output current: Over 1.5A",
                    "Line regulation: 0.01% typical",
                    "Load regulation: 0.1% typical",
                    "Current limiting protection",
                    "Thermal shutdown",
                    "Requires only 2 external resistors"
                ),
                applications = listOf(
                    "Variable power supplies",
                    "Battery chargers",
                    "Adjustable voltage sources",
                    "Current regulators",
                    "Laboratory power supplies",
                    "LED drivers with adjustable brightness"
                ),
                category = "Voltage Regulators",
                pinDrawableRes = R.drawable.ic_lm317,
                specifications = mapOf(
                    "Output Voltage Range" to "1.25V - 37V",
                    "Input-Output Differential" to "3V min",
                    "Max Input Voltage" to "40V",
                    "Output Current" to "1.5A typical, 2.2A max",
                    "Load Regulation" to "0.1%"
                )
            ),
            Ic(
                id = 4,
                name = "741 Op-Amp",
                shortDescription = "General-purpose operational amplifier",
                fullDescription = "The 741 is a classic general-purpose operational amplifier suitable for a wide range of analog circuit applications including amplifiers, comparators, and filters.",
                features = listOf(
                    "High gain: 200,000 typical",
                    "Wide power supply range: ±3V to ±18V",
                    "Short circuit protection",
                    "Offset voltage null capability",
                    "Large input voltage range",
                    "No latch-up problems"
                ),
                applications = listOf(
                    "Signal amplification",
                    "Active filters (low-pass, high-pass, band-pass)",
                    "Comparator circuits",
                    "Voltage followers",
                    "Instrumentation amplifiers",
                    "Summing amplifiers"
                ),
                category = "Operational Amplifiers",
                pinDrawableRes = R.drawable.ic_741,
                specifications = mapOf(
                    "Supply Voltage" to "±3V to ±18V",
                    "Input Offset Voltage" to "2mV max",
                    "Gain Bandwidth Product" to "1MHz",
                    "Slew Rate" to "0.5V/µs",
                    "Input Impedance" to "2MΩ"
                )
            ),
            Ic(
                id = 5,
                name = "LM324 Quad Op-Amp",
                shortDescription = "Quad operational amplifier IC",
                fullDescription = "The LM324 consists of four independent high-gain operational amplifiers in a single 14-pin package, designed to operate from a single power supply.",
                features = listOf(
                    "Four independent op-amps",
                    "Single supply operation: 3V to 32V",
                    "Low input bias current",
                    "Internally frequency compensated",
                    "Wide bandwidth: 1.2MHz",
                    "Large DC voltage gain: 100dB"
                ),
                applications = listOf(
                    "Multi-channel signal processing",
                    "Active filters",
                    "Transducer amplifiers",
                    "DC gain blocks",
                    "Comparator applications",
                    "Sensor signal conditioning"
                ),
                category = "Operational Amplifiers",
                pinDrawableRes = R.drawable.ic_lm324,
                specifications = mapOf(
                    "Supply Voltage" to "3V - 32V (single), ±1.5V - ±16V (dual)",
                    "DC Voltage Gain" to "100dB",
                    "Unity Gain Bandwidth" to "1.2MHz",
                    "Input Offset Voltage" to "2mV",
                    "Supply Current" to "800µA per op-amp"
                )
            ),
            Ic(
                id = 6,
                name = "7400 NAND Gate",
                shortDescription = "Quad 2-input NAND gate",
                fullDescription = "The 7400 contains four independent 2-input NAND gates. It's a fundamental building block in digital electronics and part of the 7400 series TTL logic family.",
                features = listOf(
                    "Four independent NAND gates",
                    "TTL compatible",
                    "Fast switching speed",
                    "Wide operating voltage: 4.75V to 5.25V",
                    "High noise immunity",
                    "Standard 14-pin DIP package"
                ),
                applications = listOf(
                    "Logic gate operations",
                    "Boolean algebra implementation",
                    "Digital clock circuits",
                    "Flip-flop circuits",
                    "Inverter (single input)",
                    "Universal logic gate applications"
                ),
                category = "Digital Logic Gates",
                pinDrawableRes = R.drawable.ic_7400,
                specifications = mapOf(
                    "Supply Voltage" to "5V ±0.25V",
                    "Propagation Delay" to "10ns typical",
                    "Power Dissipation" to "10mW per gate",
                    "Fan-out" to "10 TTL loads",
                    "Operating Temperature" to "0°C to 70°C"
                )
            ),
            Ic(
                id = 7,
                name = "7408 AND Gate",
                shortDescription = "Quad 2-input AND gate",
                fullDescription = "The 7408 IC contains four independent 2-input AND gates, essential for digital logic operations and Boolean algebra implementations.",
                features = listOf(
                    "Four independent AND gates",
                    "TTL logic family",
                    "High-speed operation",
                    "Standard TTL outputs",
                    "14-pin DIP package",
                    "Compatible with other 7400 series"
                ),
                applications = listOf(
                    "Logic AND operations",
                    "Address decoding",
                    "Enable/disable circuits",
                    "Signal gating",
                    "Digital multiplexing",
                    "Boolean function implementation"
                ),
                category = "Digital Logic Gates",
                pinDrawableRes = R.drawable.ic_7408,
                specifications = mapOf(
                    "Supply Voltage" to "5V ±0.25V",
                    "Propagation Delay" to "11ns typical",
                    "Input HIGH Voltage" to "2V min",
                    "Input LOW Voltage" to "0.8V max",
                    "Output Current" to "16mA max"
                )
            ),
            Ic(
                id = 8,
                name = "7432 OR Gate",
                shortDescription = "Quad 2-input OR gate",
                fullDescription = "The 7432 provides four independent 2-input OR gates in a single IC package for digital logic applications.",
                features = listOf(
                    "Four independent OR gates",
                    "TTL compatible",
                    "High-speed switching",
                    "Wide supply voltage tolerance",
                    "Standard 14-pin configuration",
                    "Low power consumption"
                ),
                applications = listOf(
                    "Logic OR operations",
                    "Signal combining",
                    "Priority encoding",
                    "Multiplexer circuits",
                    "Digital control systems",
                    "Boolean algebra circuits"
                ),
                category = "Digital Logic Gates",
                pinDrawableRes = R.drawable.ic_7432,
                specifications = mapOf(
                    "Supply Voltage" to "5V ±0.25V",
                    "Propagation Delay" to "12ns typical",
                    "Power Dissipation" to "10mW per gate",
                    "Fan-out" to "10 TTL loads",
                    "Input Voltage HIGH" to "2V min"
                )
            ),
            Ic(
                id = 9,
                name = "7486 XOR Gate",
                shortDescription = "Quad 2-input Exclusive-OR gate",
                fullDescription = "The 7486 contains four independent 2-input XOR gates, useful for comparison, parity checking, and arithmetic operations.",
                features = listOf(
                    "Four independent XOR gates",
                    "TTL logic levels",
                    "Performs Exclusive-OR function",
                    "Standard 14-pin package",
                    "High-speed operation",
                    "Compatible with 7400 series"
                ),
                applications = listOf(
                    "Parity generators and checkers",
                    "Comparator circuits",
                    "Adder circuits",
                    "Error detection",
                    "Data encryption",
                    "Controlled inverters"
                ),
                category = "Digital Logic Gates",
                pinDrawableRes = R.drawable.ic_7486,
                specifications = mapOf(
                    "Supply Voltage" to "5V ±0.25V",
                    "Propagation Delay" to "14ns typical",
                    "Power Dissipation" to "30mW per gate",
                    "Output Current" to "16mA",
                    "Operating Temperature" to "0°C to 70°C"
                )
            ),
            Ic(
                id = 10,
                name = "4017 Decade Counter",
                shortDescription = "CMOS decade counter with 10 decoded outputs",
                fullDescription = "The CD4017 is a 5-stage divide-by-10 Johnson counter with 10 decoded outputs and a carry out bit, widely used in sequential circuits.",
                features = listOf(
                    "10 decoded outputs (0-9)",
                    "Built-in clock and reset",
                    "High noise immunity",
                    "Wide supply voltage: 3V to 15V",
                    "Low power consumption",
                    "Cascadable design"
                ),
                applications = listOf(
                    "Sequential LED lighting",
                    "Decade counting circuits",
                    "Frequency division",
                    "Event sequencing",
                    "Digital dice",
                    "Traffic light controllers"
                ),
                category = "Counters & CMOS",
                pinDrawableRes = R.drawable.ic_4017,
                specifications = mapOf(
                    "Supply Voltage" to "3V - 18V",
                    "Clock Frequency" to "5MHz at 10V",
                    "Supply Current" to "10µA typical",
                    "Output Current" to "10mA",
                    "Propagation Delay" to "200ns"
                )
            ),
            Ic(
                id = 11,
                name = "7474 D Flip-Flop",
                shortDescription = "Dual D-type positive-edge-triggered flip-flop",
                fullDescription = "The 7474 contains two independent D-type flip-flops with set and reset capabilities, essential for data storage and synchronization.",
                features = listOf(
                    "Dual D flip-flops",
                    "Positive edge-triggered",
                    "Asynchronous set and reset",
                    "TTL compatible",
                    "Low power dissipation",
                    "Standard 14-pin package"
                ),
                applications = listOf(
                    "Data storage registers",
                    "Frequency division",
                    "Counter circuits",
                    "Shift registers",
                    "Data synchronization",
                    "Control signal generation"
                ),
                category = "Flip-Flops",
                pinDrawableRes = R.drawable.ic_7474,
                specifications = mapOf(
                    "Supply Voltage" to "5V ±0.25V",
                    "Propagation Delay" to "13ns typical",
                    "Clock Frequency" to "25MHz max",
                    "Setup Time" to "20ns",
                    "Hold Time" to "5ns"
                )
            ),
            Ic(
                id = 12,
                name = "74HC595 Shift Register",
                shortDescription = "8-bit serial-in, parallel-out shift register",
                fullDescription = "The 74HC595 is an 8-bit shift register with output latches, allowing serial-to-parallel data conversion with storage capability.",
                features = listOf(
                    "8-bit serial input",
                    "8-bit parallel output",
                    "Storage register with latch",
                    "3-state outputs",
                    "Cascadable for expansion",
                    "Low power CMOS"
                ),
                applications = listOf(
                    "LED matrix control",
                    "Microcontroller I/O expansion",
                    "Serial data to parallel conversion",
                    "Display drivers (7-segment, LCD)",
                    "Digital multiplexing",
                    "Port expansion"
                ),
                category = "Shift Registers",
                pinDrawableRes = R.drawable.ic_74hc595,
                specifications = mapOf(
                    "Supply Voltage" to "2V - 6V",
                    "Clock Frequency" to "100MHz at 6V",
                    "Output Current" to "35mA per pin",
                    "Power Dissipation" to "500mW",
                    "Propagation Delay" to "15ns"
                )
            ),
            Ic(
                id = 13,
                name = "LM35 Temperature Sensor",
                shortDescription = "Precision centigrade temperature sensor",
                fullDescription = "The LM35 is a precision integrated-circuit temperature sensor whose output voltage is linearly proportional to the Celsius temperature.",
                features = listOf(
                    "Calibrated directly in Celsius",
                    "Linear output: +10mV/°C",
                    "0.5°C accuracy at 25°C",
                    "Wide temperature range: -55°C to +150°C",
                    "Low self-heating: 0.08°C in still air",
                    "Low impedance output"
                ),
                applications = listOf(
                    "Temperature monitoring systems",
                    "Environmental control",
                    "Battery management",
                    "HVAC systems",
                    "Industrial process control",
                    "Weather stations"
                ),
                category = "Sensors",
                pinDrawableRes = R.drawable.ic_lm35,
                specifications = mapOf(
                    "Operating Voltage" to "4V - 30V",
                    "Scale Factor" to "10mV/°C",
                    "Accuracy" to "±0.5°C at 25°C",
                    "Temperature Range" to "-55°C to +150°C",
                    "Output Impedance" to "0.5Ω"
                )
            ),
            Ic(
                id = 14,
                name = "ATmega328P Microcontroller",
                shortDescription = "8-bit AVR microcontroller (Arduino Uno chip)",
                fullDescription = "The ATmega328P is a high-performance 8-bit AVR RISC-based microcontroller, famously used in Arduino Uno boards. It combines 32KB flash memory with rich peripheral set.",
                features = listOf(
                    "32KB Flash memory",
                    "2KB SRAM, 1KB EEPROM",
                    "23 I/O pins",
                    "6 PWM channels",
                    "8-channel 10-bit ADC",
                    "16MHz operation"
                ),
                applications = listOf(
                    "Arduino projects",
                    "Embedded systems",
                    "IoT devices",
                    "Robotics control",
                    "Home automation",
                    "Data logging systems"
                ),
                category = "Microcontrollers",
                pinDrawableRes = R.drawable.ic_atmega328p,
                specifications = mapOf(
                    "Operating Voltage" to "1.8V - 5.5V",
                    "Flash Memory" to "32KB",
                    "SRAM" to "2KB",
                    "Clock Speed" to "Up to 20MHz",
                    "I/O Pins" to "23 digital"
                )
            ),
            Ic(
                id = 15,
                name = "8051 Microcontroller",
                shortDescription = "Classic 8-bit microcontroller",
                fullDescription = "The 8051 is a classic 8-bit microcontroller with Harvard architecture, featuring on-chip RAM, ROM, and four I/O ports. It's widely used in education and embedded systems.",
                features = listOf(
                    "8-bit CPU",
                    "4KB on-chip ROM",
                    "128 bytes RAM",
                    "32 I/O lines (4 ports)",
                    "2 timers/counters",
                    "Full-duplex UART"
                ),
                applications = listOf(
                    "Industrial automation",
                    "Embedded control systems",
                    "Automotive electronics",
                    "Educational projects",
                    "Instrumentation",
                    "Communication systems"
                ),
                category = "Microcontrollers",
                pinDrawableRes = R.drawable.ic_8051,
                specifications = mapOf(
                    "Operating Voltage" to "5V ±10%",
                    "ROM" to "4KB",
                    "RAM" to "128 bytes",
                    "Clock Frequency" to "12MHz typical",
                    "I/O Ports" to "4 (32 pins total)"
                )
            )
        )
    }

    fun getIcById(id: Int): Ic? {
        return getAllIcs().find { it.id == id }
    }

    fun searchIcs(query: String): List<Ic> {
        if (query.isBlank()) return getAllIcs()
        return getAllIcs().filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.shortDescription.contains(query, ignoreCase = true) ||
                    it.category.contains(query, ignoreCase = true)
        }
    }
}

