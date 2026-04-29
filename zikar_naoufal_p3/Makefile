CXX = g++
CXXFLAGS = -Wall -Wextra -pedantic -std=c++14 -g -I./include
LDFLAGS = 

SRC_DIR = src
INC_DIR = include
OBJ_DIR = build
DOC_DIR = doc
BIN_DIR = .

TARGET = $(BIN_DIR)/programa

SRCS = $(wildcard $(SRC_DIR)/*.cpp)
OBJS = $(patsubst $(SRC_DIR)/%.cpp,$(OBJ_DIR)/%.o,$(SRCS))

all: $(TARGET)

$(TARGET): $(OBJS)
	$(CXX) $(LDFLAGS) -o $@ $^

$(OBJ_DIR)/%.o: $(SRC_DIR)/%.cpp | $(OBJ_DIR)
	$(CXX) $(CXXFLAGS) -c $< -o $@

$(OBJ_DIR):
	mkdir -p $(OBJ_DIR)

doc:
	doxygen $(DOC_DIR)/Doxyfile

clean:
	rm -rf $(OBJ_DIR)/*.o $(TARGET)
	rm -rf $(DOC_DIR)/html $(DOC_DIR)/latex

.PHONY: all clean doc