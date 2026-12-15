# Design explanation
This is a pirate class that creates a pirate and their pet.
**Why is this topic personal or humorous to you?**
I think pirates are kinda funny and it seemed easy to make a class out  of.
**What does each class represent and why does the primary class contain an object of the second class?**
The primary class is pirate and the secondary class is pet. Every pirate has a pet, whether that be a parrot, cat, or some other.
**What defaults does your no-argument constructor use, and why?**
It sets age to 40, name to Pirate Placeholder, wearsHat to true, and lootValue to 1000.0. I feel like these values make sense for an average pirate.
**What is the purpose of your third constructor? Which arguments does it accept?**
The purpose of my third constructor is to create the pirate Blackbeard. It accepts pirateAge and lootValue because it can represent Blackbeard at different times in his life.
**How do you ensure the creation counter increases exactly once per object?**
I only add 1 to the creation counter in the constructors, so it will only increase by 1 when a new object is created.
**What does your tester demonstrate?**
It demonstrates how the get and set methods affect the Pirate objects, and the functionality of my toString method.