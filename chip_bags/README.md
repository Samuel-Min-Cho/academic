#  jupyter-venv
```
python -m venv jupyter-venv

source jupyter-env/bin/activate

pip install -r requirements.txt

jupyter-lab

deactivate 
```

# 1) CNNforChipBrands 
## Imports 
```python
import numpy as np
import tensorflow as tf
import seaborn as sns
import os
import matplotlib.pyplot as plt
from tensorflow.keras import models, layers
from tensorflow.keras.layers import Input
from tensorflow.keras.preprocessing import image
from tensorflow.keras.utils import to_categorical
from tensorflow.keras.preprocessing.image import ImageDataGenerator
from sklearn.model_selection import train_test_split, StratifiedKFold
from sklearn.metrics import accuracy_score, confusion_matrix, roc_curve, auc
from sklearn.preprocessing import LabelEncoder
```

## Load Images 
```python
x_data = []: image data 
y_data = []: image label
class_name = ['doritos', 'lays']

# convert each image to numpy array 
img_array = image.img_to_array(img)
x_data.append(img_array)
y_data.aapend(class_name)

# convert the list of images to a numpy array
x_data = np.array(x_data)

# encode labels as integers using LabelEncoder
label_encoder = labelEncoder()
y_data = label_encoder.fit_transform (y_data)
# convert labels to on-hot encoding 
y_data = to_categorical(y_data) 

```
## Data clustering
```python
x_data_binary = x_data
y_data_binary = np.argmax(y_data, axis=1) 
y_data_binray = np.where(y_data_binary ==0, 0, 1)

# upsacle images 
x_data_binary_upscaled = np.array([tf.image.resize(img, IMG_SIZE, method='bicubic') for img in x_data_binary]) / 255.0

# Split data into 80% training 20% testing
# sklearn.model_selection import train_test_split 
x_train, x_test, y_train, y_test = train_test_split(x_data_binary_upscaled, y_data_binary, test_size=0.2, random_state=42, stratify=y_data_binary)

# data augmentation defintion
datagen = ImageDataGenerator(
    rotation_range=15,
    width_shift_range=0.1,
    height_shift_range=0.1,
    horizontal_flip=True
)
```

## CNN model Layers
``` python
# Define CNN model architecture for binary classification
def create_model():
    model = models.Sequential([
        Input(shape=(128, 128, 3)),  # Explicit Input layer
        
        # Layer 1: simple features 
        layers.Conv2D(32, (3, 3), activation='relu'),
        layers.MaxPooling2D((2, 2)),
        
        # layer 2: complex patterns 
        layers.Conv2D(64, (3, 3), activation='relu'),
        layers.MaxPooling2D((2, 2)),
        
        # layer 3: high level concepts 
        layers.Conv2D(128, (3, 3), activation='relu'),
        layers.MaxPooling2D((2, 2)),
        
        # Flatten + Dense 
        layers.Flatten(),
        layers.Dense(64, activation='relu'),
        layers.Dense(1, activation='sigmoid')  # Sigmoid for binary classification
    ])
    model.compile(optimizer='adam', loss='binary_crossentropy', metrics=['accuracy'])
    return model

```
## 5 fold stratified cross-validation 
*stratified*: arranged in distinct layers / levels / strata 

```python
skf = StratifiedKFold(n_splits=5, shuffle=True, random_state=42)

x_train_fold, x_val_fold = x_train[train_index], x_train[val_index]
y_train_fold, y_val_fold = y_train[train_index], y_train[val_index]

# Fit the model with data augmentation without additional arguments
history = model.fit(
	datagen.flow(x_train_fold, y_train_fold, batch_size=64),
	epochs=10,
	validation_data=(x_val_fold, y_val_fold),
	verbose=1
)
```

## results
```python
1) average accuray & loss across folds
	- accuracy & validation accuracy 
	- loss & validation loss 
2) average learing curves
	- avg training accuracy
	- avg validation accuracy  
3) test the final model on the test set
	- test accuracy 
	- confusion matrix 
	- ROC curve
```

# 2) CNNChipsOrNot
- Same type of a model used in the previous training, but different data sets 
- Same training methodology 

# 3) DoritosOrLays
## process_image
``` python
# resize image 
img = image.load_img(image_path, target_size=img_size)  
# img to numpy array 
img_array = image.img_to_array(img)  
# Add batch dimension
img_array = np.expand_dims(img_array, axis=0)  
# normalize
img_array = img_array / 255.0 
```
## enhance_image_for_ocr
```python
1) convert to gray scale
2) apply sharpening filter 
3) Normalize contrast
4) apply binary thresholding 
5) resize the image 
6) save 
```
## extract_tax_with_easyocr
```python
reader = easyocr.Reader(['en'])
# extract text with bounding box & confidence 
results = reader.readtext(image_path, detail=1)
```

## Results
**Use the models created from the previous steps**

```python 
# optionally search for flavour-specific keywords 
keywords = ['BBQ', 'Cheddar', 'Spicy', 'Sour Cream', 'Onion', 'Salt', 'Vinegar', 'Classic', 'Classique', 'Nacho', 'Cheese']
detected_flavors = [keyword for keyword in keywords if keyword.lower() in extracted_text.lower()]
if detected_flavors:
    print("\nDetected Flavors:")
    print(", ".join(detected_flavors))
else:
    print("\nNo specific flavors detected.")
```

- Thus, there are two results at the end:
	1) CNN model predicting whether the photo is a chip_bag or not 
	2) OCR finding the flavour-specific keywords  
