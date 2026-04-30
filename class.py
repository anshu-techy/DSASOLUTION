class GrandFather:
    def land(self):
        print("GrandFather owns land")
class Father(GrandFather):
    def house(self):
        print("Father owns a house")
class Child(Father):
    def car(self):
        print("Child owns a car")
c = Child()
c.land()    
c.house()   
c.car()     