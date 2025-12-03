import sys
import os
target_path = os.path.abspath(os.path.join(os.path.dirname(__file__), '../../models/screenclassification'))
print("DEBUG: sys.path[0] =", target_path)
print("DEBUG: files in target_path:", os.listdir(target_path))
sys.path.insert(0, target_path)
import ui_models  # Now this will always work
from ui_models import UIScreenClassifier

from tqdm import tqdm
import glob
import torch

# Robust checkpoint path resolution
script_dir = os.path.dirname(os.path.abspath(__file__))
checkpoints_dir = os.path.abspath(os.path.join(script_dir, '../../downloads/checkpoints'))
pattern = os.path.join(checkpoints_dir, '*.ckpt')
checkpoints = glob.glob(pattern)
print("DEBUG: Found checkpoints:", checkpoints)
for checkpoint in tqdm(checkpoints):
    m = UIScreenClassifier.load_from_checkpoint(checkpoint).eval()
    s = m.to_torchscript(method="trace", example_inputs=[torch.rand(1, 3, 256, 256)])

    test_input = torch.rand(1, 3, 384, 512)
    o1 = m(test_input)
    o2 = s(test_input)

    print(torch.allclose(o1, o2))
    torch.jit.save(s, checkpoint.replace(".ckpt", ".torchscript"))